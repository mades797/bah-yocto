SUMMARY = "TODO"
DESCRIPTION = "TODO"
SECTION = "libs"
LICENSE = "GPL"
LIC_FILES_CHKSUM = "file://COPYING;md5=0eabab13a6595c6c2c76eccef773808a"

SRC_URI = "http://www.airspayce.com/mikem/bcm2835/bcm2835-${PV}.tar.gz"
SRC_URI[sha256sum] = "abc123def456"

do_configure() {
    oe_runmake distclean
    ./configure
}

do_compile() {
    # oe_runmake runs 'make' with correct parallelization and environment
    oe_runmake
}

do_install() {
    # Create destination directory for binaries (e.g., /usr/bin)
    install -d ${D}${bindir}
    
    # Call make install and pass the destination root (${D})
    # Adjust DESTDIR, PREFIX, or custom variables based on your Makefile syntax
    oe_runmake install DESTDIR=${D}${bindir}
}

# S = "${WORKDIR}/git"

# inherit python_setuptools_build_meta python3native
BBCLASSEXTEND = ""
