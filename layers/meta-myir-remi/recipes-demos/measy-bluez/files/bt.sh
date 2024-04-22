#!/bin/sh -e

echo "Start Bt..."

rtk_hciattach -n -s 115200 ttySC1 rtk_h5 &
rfkill unblock all
hciconfig up
echo "Configuration completed" > /dev/ttySC0
echo "root@myir-remi-1g:~# " > /dev/ttySC0
exit 0

