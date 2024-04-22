# MYIR - 2022   Mark .
DESCRIPTION = "QT-DEMO for MYiR"

inherit systemd
#inherit qmake5
#inherit gettext
#inherit pythonnative
#inherit perlnative
#inherit distro_features_check

#DEPENDS = "zlib glibc ncurses qtbase  "
DEPENDS = "zlib glibc ncurses qtbase qtquickcontrols qtquickcontrols2 qtmultimedia  "
SECTION = "libs"
LICENSE = "MIT"

LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

#SRCREV = "51219782e64843f2090563ff4b7402b6d6faa809"
#HMIV2_BRANCH ?= "hmi2.0-imx6ulx-gw-nogpu"
#HMIV2_SRC ?= "git://github.com/MYiR-Dev/mxapp.git;protocol=https" 

## github link
#SRC_URI += "${HMIV2_SRC};branch=${HMIV2_BRANCH} \
#"

## local files
SRC_URI +=" \
      file://lvgl_demo.sh \
      file://lvgl_demo \
      file://lvgl.service \
      file://stop-weston.sh \
"

S_G = "${WORKDIR}"
#S = "${WORKDIR}/git"

## compile qt demo
#do_compile[progress] = "outof:^\[(\d+)/(\d+)\]\s+"

do_install () {
      ## 
      install -d ${D}/home/ \
      install -d ${D}/usr/bin \
      install -d ${D}/lib/systemd/system/ \


      cp -r ${S_G}/lvgl_demo ${D}/home/
      cp -r ${S_G}/lvgl_demo.sh ${D}/usr/bin
      cp -r ${S_G}/stop-weston.sh ${D}/usr/bin
      install -m 0644 ${S_G}/lvgl.service ${D}/lib/systemd/system/
      #install -m 0644 ${S_G}/quit-weston.service ${D}/lib/systemd/system/
}

FILES_${PN} = " \
		/usr/bin \
                /home/ \
                /lib/systemd/system/ \
            "

#For dev packages only
INSANE_SKIP_${PN}-dev = "ldflags"
INSANE_SKIP_${PN} = "${ERROR_QA} ${WARN_QA}"
#SYSTEMD_SERVICE_${PN} = "myir.service quit-weston.service pnsn.service"
SYSTEMD_SERVICE_${PN} = "lvgl.service"
SYSTEMD_AUTO_ENABLE_${PN} = "enable"
