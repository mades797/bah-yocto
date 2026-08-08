FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI += "\
    file://asound_hp.state \
    file://asound_spk.state \
"

do_install:append() {
    install -d ${D}${localstatedir}/lib/alsa
    install -m 0644 ${WORKDIR}/asound_hp.state ${D}${localstatedir}/lib/alsa/asound_hp.state
    install -m 0644 ${WORKDIR}/asound_spk.state ${D}${localstatedir}/lib/alsa/asound_spk.state
}
