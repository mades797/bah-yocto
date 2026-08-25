SUMMARY = "Display controller"
DESCRIPTION = "Python module used to control the display"
SECTION = "app"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=c8a713a68fc526c28e9946d088f455ce"

DEPENDS += "python3"
DEPENDS += "python3-pybind11"

SRC_URI = "git://github.com/mades797/display-controller.git;protocol=https;branch=main"
SRCREV = "da35c3d18766aeb9f25d7f08029f46289bfe0d95"

S = "${WORKDIR}/git"

inherit cmake
inherit python3-dir

EXTRA_OECMAKE += "-DPython3_ROOT_DIR=${STAGING_DIR_TARGET}${prefix} -DNO_TESTS=ON"

do_install() {
    install -d ${D}${PYTHON_SITEPACKAGES_DIR}
    install -m 0755 ${B}/display_controller.cpython* ${D}${PYTHON_SITEPACKAGES_DIR}/display_controller.so
}

FILES:${PN} += "${PYTHON_SITEPACKAGES_DIR}/display_controller.so"
BBCLASSEXTEND = ""
