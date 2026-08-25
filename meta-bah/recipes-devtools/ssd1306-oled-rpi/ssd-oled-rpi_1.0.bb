SUMMARY = "TODO"
DESCRIPTION = "TODO"
SECTION = "libs"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=45dac50c0d9d439306020696af91dcd4"
DEPENDS += "bcm2835"
SRC_URI = "git://github.com/gavinlyonsrepo/SSD1306_OLED_RPI.git;protocol=https;branch=main"
SRCREV = "d1e0baff734580d6770f78a0bb4335ef21526f38"

S = "${WORKDIR}/git"

EXTRA_OEMAKE = "\
    'CXX=${CXX}' \
    'CCFLAGS=${CXXFLAGS} -I${STAGING_INCDIR} -Iinclude/' \
    'LDFLAGS=${LDFLAGS} -lbcm2835' \
"

do_compile() {
    oe_runmake
}

do_install() {
    # Add your installation steps here
    install -d ${D}${libdir}
    install -d ${D}/usr/include
    bbwarn "WORKDIR: ${WORKDIR}"
    bbwarn "S: ${S}"
    bbwarn "pwd: $(pwd)"
    bbwarn "files: $(ls -l obj)"
    install -m 0755 ${S}/*.so* ${D}${libdir}/
    ln -s -r ${D}${libdir}/libSSD1306_OLED_RPI.so.1.0 ${D}${libdir}/libSSD1306_OLED_RPI.so
    install -m 0644 ${S}/include/* ${D}/usr/include
}


BBCLASSEXTEND = ""
