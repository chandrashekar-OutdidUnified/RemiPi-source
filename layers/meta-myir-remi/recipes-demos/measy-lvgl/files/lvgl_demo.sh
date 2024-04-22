#!/bin/sh -e

echo "Start LVGL..."

echo 7 > /sys/class/backlight/backlight/brightness

sleep 5
/home/lvgl_demo  &
/usr/bin/stop-weston.sh
exit 0

