SUMMARY = "TODO"
DESCRIPTION = "TODO"
SECTION = "TODO"
LICENSE = "CLOSED"

SRC_URI = "git:///home/maxime/display-controller/.git;protocol=file;branch=main"
SRCREV = "${AUTOREV}"

DEPENDS += "ssd-oled-rpi"

EXTRA_OEMAKE = "\
    'CXX=${CXX}' \
    'CCFLAGS=${CXXFLAGS} -I${STAGING_INCDIR} -Iinclude/' \
    'LDFLAGS=${LDFLAGS} -lbcm2835' \
"

do_compile() {
    oe_runmake
}