FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append = " file://override.conf"

do_install:append() {
    install -d ${D}${systemd_system_unitdir}/systemd-networkd-wait-online.service.d
    install -m 0644 ${WORKDIR}/override.conf \
        ${D}${systemd_system_unitdir}/systemd-networkd-wait-online.service.d/override.conf
}

FILES:${PN} += "${systemd_system_unitdir}/systemd-networkd-wait-online.service.d/override.conf"
