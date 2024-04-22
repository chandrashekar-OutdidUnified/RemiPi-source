SUMMARY = "A ethercat module"
SECTION = "kernel/modules"
LICENSE = "GPLv2"
DEPENDS += "linux-myir"
#LIC_FILES_CHKSUM = " \
#        file://license.txt;md5=cb3fafce16f75fbf0a8c7b8ae2233318 "
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

PN = "measy-ethercat"

inherit module

SRC_URI = "file://ethercat-stable-1.5.tar.bz2"

S = "${WORKDIR}/ethercat-stable-1.5"

do_unpack_append() {
    bb.build.exec_func('do_unpack_ethercat-stable-1.5', d)
}

do_unpack_ethercat() {
    tar -xvf ${WORKDIR}/ethercat-stable-1.5.tar.bz2 -C ${WORKDIR}/ethercat-stable-1.5
}

#MALI_KBASE_DIR = "drivers/gpu/arm/midgard"
EXTRA_OEMAKE = 'KDIR="${STAGING_KERNEL_DIR}" \
                ARCH="${ARCH}" \
                BUILD=release \
                CROSS_COMPILE="${CROSS_COMPILE}" \
                '
module_do_compile() {
        cd ${WORKDIR}/ethercat-stable-1.5
        ./bootstrap
        ./configure --with-linux-dir=${STAGING_KERNEL_DIR}/../kernel-build-artifacts   --enable-8139too=no  --enable-generic=yes --host=${CROSS_COMPILE}
        oe_runmake
        oe_runmake modules
}


#MODULES_MODULE_SYMVERS_LOCATION = "${S}"
#FILES_${PN} += "/lib/modules"
FILES_${PN}-extra += "/lib/modules/${KERNEL_VERSION}/extra"
FILES_${PN} += "${WORKDIR}/ethercat-stable-1.5/output"
FILES_${PN} += "/bin"
FILES_${PN} += "/sbin"
FILES_${PN} += "/etc/init.d"
FILES_${PN} += "/etc"
FILES_${PN} += "/lib64"
#FILES_${PN} = " \
#        /lib/modules/${KERNEL_VERSION}/extra/ec_master.ko \
#"



module_do_install() {
        install -d ${D}/lib/modules/${KERNEL_VERSION}/extra
        install -d ${D}/${WORKDIR}/ethercat-stable-1.5/output
        install -d ${D}/sbin \
        install -d ${D}/bin \
        install -d ${D}/etc/init.d \
        install -d ${D}/etc \
        install -d ${D}/lib64 \



        cd ${WORKDIR}/ethercat-stable-1.5
        oe_runmake install DESTDIR=${WORKDIR}/ethercat-stable-1.5/output
        install -m 644 master/ec_master.ko ${D}/lib/modules/${KERNEL_VERSION}/extra/
        install -m 644 devices/ec_generic.ko ${D}/lib/modules/${KERNEL_VERSION}/extra/
        install -m 644 Module.symvers ${STAGING_KERNEL_BUILDDIR}/ethercat.symvers

        cp -r output/usr/local/bin/* ${D}/bin
        cp -r output/usr/local/sbin/ethercatctl ${D}/sbin
        cp -r output/usr/local/etc/ethercat.conf ${D}/etc
        cp -r output/usr/local/etc/init.d/* ${D}/etc/init.d
        cp -r output/usr/local/etc/sysconfig ${D}/etc
        cp -r output/usr/local/lib/libethercat.* ${D}/lib64
        cp -r output/usr/local/lib/pkgconfig ${D}/lib64
}

#PACKAGES = "\
#        ${PN} \
#"

RPROVIDES_${PN} += "measy-ethercat"

#KERNEL_MODULE_AUTOLOAD_append = "ec_master"
