inherit pkgconfig cmake systemd

SUMMARY = "Telematics SDK Samples"
DESCRIPTION = "Telematics SDK Samples"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH        =+ "${WORKSPACE}:"
SRC_URI          = "file://${@d.getVar('SRC_DIR', True).replace('${WORKSPACE}/', '')}"
PACKAGE_ARCH    ?= "${MACHINE_ARCH}"
SRC_DIR = "${WORKSPACE}/telux/public/"
S = "${WORKDIR}/telux/public/samples"
SRC_URI += "file://cv2x.conf"

FILES_${PN} += "${systemd_unitdir}"

EXTRA_OECMAKE += "${@bb.utils.contains('DISTRO_FEATURES', 'systemd', '-DWITH_SYSTEMD:BOOL=ON', '', d)}"
EXTRA_OECMAKE += "${@bb.utils.contains('MACHINE_FEATURES', 'cv2x-only', '-DMACHINE_HAS_CV2X_ONLY=ON', '', d)} "
EXTRA_OECMAKE += "${@bb.utils.contains('MACHINE_FEATURES', 'wwan-plus-cv2x', '-DMACHINE_HAS_CV2X=ON', '', d)} "

SYSTEMD_SERVICE_${PN} = "${@bb.utils.contains('MACHINE_FEATURES', 'pps', 'chrony-sock.service', '', d)}"

SRCREV = "${AUTOREV}"

do_install_append() {
    if ${@bb.utils.contains('DISTRO_FEATURES', 'deprivileged-user', 'true', 'false', d)}; then
        install -d ${D}${systemd_unitdir}/system/cv2x.service.d
        install -m 0644 ${WORKDIR}/cv2x.conf -D ${D}${systemd_unitdir}/system/cv2x.service.d/cv2x.conf

        install -d ${D}${systemd_unitdir}/system/cv2x-pad.service.d
        install -m 0644 ${WORKDIR}/cv2x.conf -D ${D}${systemd_unitdir}/system/cv2x-pad.service.d/cv2x.conf
    fi
}

DEPENDS += "telux telux-lib systemd"
