inherit pkgconfig cmake pythonnative systemd

SUMMARY = "Telephony service for QTI's Modem"
DESCRIPTION = "Telephony service for QTI's Modem"

LICENSE = "Apache-2.0 & BSD-3-Clause-Clear"

LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

LIC_FILES_CHKSUM += "file://${COREBASE}/meta-qti-bsp/files/common-licenses/\
BSD-3-Clause-Clear;md5=48b43ba58d0f8e9ef3704313a46b7a43"

FILESPATH        =+ "${WORKSPACE}:"
SRC_URI          = "file://${@d.getVar('SRC_DIR', True).replace('${WORKSPACE}/', '')}"
PACKAGE_ARCH    ?= "${MACHINE_ARCH}"
SRC_DIR = "${WORKSPACE}/telux/services/ril"
S = "${WORKDIR}/telux/services/ril"

EXTRA_OECMAKE += "${@bb.utils.contains('MACHINE_FEATURES', 'external-ap', '-DRIL_FOR_EXTERNAL_AP=ON', '', d)}"
EXTRA_OECMAKE += "${@bb.utils.contains('MACHINE_FEATURES', 'cv2x-only', '-DMACHINE_HAS_CV2X_ONLY=ON', '', d)}"
EXTRA_OECMAKE += "${@bb.utils.contains('DISTRO_FEATURES', 'deprivileged-user', '-DTELUX_DEPRIVILEGE_ENABLED=ON', '', d)}"
DEPENDS += "glib-2.0 nanopb protobuf-native python-protobuf-native python-six-native"

SYSTEMD_SERVICE_${PN} = "${@bb.utils.contains('MACHINE_FEATURES', 'cv2x-only', '', 'rild.service rild2.service', d)}"

do_install_append() {
# '@LIBDIR@' is a placeholder in rild.service for the lib directory path.
# Replace this with ${libdir} to get the correct absolute path for the machine.
    if [ -f ${D}${systemd_unitdir}/system/rild.service ]; then
        sed -i -e 's#@LIBDIR@#${libdir}#g' ${D}${systemd_unitdir}/system/rild.service
    fi
}

FILES_${PN} += "/etc/initscripts/rild_launcher.sh"
