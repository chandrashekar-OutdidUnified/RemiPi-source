# MYIR - 2023   Mark .
DESCRIPTION = "BLUE-DEMO for MYiR"

inherit systemd

DEPENDS = "zlib glibc ncurses  "
SECTION = "libs"
LICENSE = "MIT"

LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"



## local files
SRC_URI +=" \
      file://hcieventmask \
      file://hcisecfilter \
      file://firmware \
      file://rtk_hciattach \
      file://bt.sh \
      file://bt.service \
"

S_G = "${WORKDIR}"
#S = "${WORKDIR}/git"

## compile qt demo
#do_compile[progress] = "outof:^\[(\d+)/(\d+)\]\s+"

do_install () {
      ## 
      install -d ${D}/usr/bin \
      install -d ${D}/etc/systemd/system/
      install -d ${D}/lib/systemd/system-preset/
      install -d ${D}/lib/
      install -d ${D}/lib/systemd/system/


      cp -r ${S_G}/hcieventmask ${D}/usr/bin/
      cp -r ${S_G}/hcisecfilter ${D}/usr/bin/
      cp -r ${S_G}/firmware ${D}/lib/

      cp -r ${S_G}/rtk_hciattach ${D}/usr/bin/
      cp -r ${S_G}/bt.sh ${D}/usr/bin/

       install -m 0644 ${S_G}/bt.service ${D}/lib/systemd/system/
}

FILES_${PN} = " \
               /usr/bin \
             /lib/systemd/system/ \
           /lib/ \
            "

#For dev packages only
INSANE_SKIP_${PN}-dev = "ldflags"
INSANE_SKIP_${PN} = "${ERROR_QA} ${WARN_QA}"
SYSTEMD_SERVICE_${PN} = "bt.service"
SYSTEMD_AUTO_ENABLE_${PN} = "enable"
