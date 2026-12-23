#!/bin/sh
set -eu

cd "$(CDPATH= cd "$(dirname "$0")/.." && pwd)"

usage() {
  printf "%s\n" "Usage: sh tools/run-tests.sh list | --allow-sut one CASE | --allow-sut group AREA | --allow-sut all" >&2
  exit 64
}
allow_sut=false
if [ "${1-}" = "--allow-sut" ]; then allow_sut=true; shift; fi
case "${1-}" in
  list)
    [ "$#" -eq 1 ] || usage
    printf '%s\n' \
      'login-success [login] Логин валидной парой' \
      'login-wrong-password [login] Неверный пароль' \
      'login-missing-password [login] Пароль не заполнен' \
      'login-wrong-username [login] Логин не существует' \
      'login-empty-username [login] Логин не заполнен' \
      'login-both-empty [login] Логин и пароль не заполнены' \
      'login-short-username [login] Логин короче минимума' \
      'login-short-password [login] Пароль короче минимума' \
      'home-after-login [home] Главная после входа' \
      'home-anon [home] Главная без сессии'
    exit 0 ;;
  one|group) [ "$#" -eq 2 ] || usage ;;
  all) [ "$#" -eq 1 ] || usage ;;
  *) usage ;;
esac

require_sut() {
  [ "$allow_sut" = true ] || {
    printf "%s\n" "BLOCKED: approve external SUT access and any selected registration writes before using --allow-sut." >&2
    exit 77
  }
}

case "$1:${2-}" in
  'one:login-success') selector=tests.LoginTest.successfulLoginTest ;;
  'one:login-wrong-password') selector=tests.LoginTest.wrongPasswordTest ;;
  'one:login-missing-password') selector=tests.LoginTest.missingPasswordTest ;;
  'one:login-wrong-username') selector=tests.LoginTest.wrongUsernameTest ;;
  'one:login-empty-username') selector=tests.LoginTest.emptyUsernameTest ;;
  'one:login-both-empty') selector=tests.LoginTest.missingCredentialsTest ;;
  'one:login-short-username') selector=tests.LoginTest.shortUsernameTest ;;
  'one:login-short-password') selector=tests.LoginTest.shortPasswordTest ;;
  'one:home-after-login') selector=tests.HomeTest.homeLayoutAfterLoginTest ;;
  'one:home-anon') selector=tests.HomeTest.anonymousHomeTest ;;
  'group:login') selector=tests.LoginTest ;;
  'group:home') selector=tests.HomeTest ;;
  'all:')
    require_sut
    printf '%s\n' '+ gradle --offline test'
    exec gradle --offline test
    ;;
  *) usage ;;
esac

require_sut
printf "+ gradle --offline test --tests '%s'\n" "$selector"
exec gradle --offline test --tests "$selector"
