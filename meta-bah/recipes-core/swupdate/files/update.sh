#!/bin/sh
set -e
BUTTON1="0"  # gpio 13
BUTTON2="0"  # gpio 6
DEFAULT="0"

OUT_FILE="/root/sw-update-$(date).log"
{ echo "raspi-gpio get 13:"; raspi-gpio get 13; echo "raspi-gpio get 6:"; raspi-gpio get 6; echo "raspi-gpio get 26:"; raspi-gpio get 26; echo "raspi-gpio get 27:"; raspi-gpio get 27; echo "raspi-gpio get 22:"; raspi-gpio get 22; } >> "${OUT_FILE}"
# exit 0

if raspi-gpio get 13 | grep 'level=0'; then
    BUTTON1="1"
fi

if raspi-gpio get 22 | grep 'level=0'; then
    BUTTON2="1"
fi

if [ "${BUTTON1}" = "1" ] && [ "${BUTTON2}" = "1" ]; then
    echo "Buttons pressed. Using default"
    DEFAULT="1"
    IMAGE_DIR="/data/default"
else
    IMAGE_DIR="/data/update"
fi

FILE="$(find "${IMAGE_DIR}" -type f -name "*.swu" | head -n 1)"
if [ -n "${FILE}" ]; then
    echo "Found update file: ${FILE}"
    CURRENT_PART="$(swupdate -g)"
    if [ "${CURRENT_PART}" = "/dev/mmcblk0p2" ]; then
        COPY="copy2"
    else
        COPY="copy1"
    fi
    echo "Using copy: ${COPY}"
    if ! mountpoint -q /boot; then
        mount /dev/mmcblk0p1 /boot/
    fi
    if [ "${DEFAULT}" = "1" ]; then
        swupdate -e "stable,${COPY}" -H raspberrypi0-2w:1.0 -i "${FILE}" -v -p 'reboot'
    else
        swupdate -e "stable,${COPY}" -H raspberrypi0-2w:1.0 -i "${FILE}" -v
        rm "${FILE}"
        reboot
    fi
else
    echo "No update file found. Exiting."
    exit "${DEFAULT}"
fi
