inherit autotools-brokensep pkgconfig
require common-location-defines.inc

DESCRIPTION = "location integration api library"
PR = "r1"

LICENSE = "BSD-3-Clause & BSD-3-Clause-Clear"
LIC_FILES_CHKSUM += "file://${@oe.path.join(os.path.dirname(d.getVar('THISDIR')), os.pardir, 'files', 'common-licenses', 'BSD-3-Clause-Clear')};md5=63ab22bf9dd477e3a87ce5ed7724bbe5"
LIC_FILES_CHKSUM += "file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH        =+ "${WORKSPACE}:"
SRC_URI          = "file://${@d.getVar('SRC_DIR', True).replace('${WORKSPACE}/', '')}"
PACKAGE_ARCH    ?= "${MACHINE_ARCH}"
SRC_URI = "file://vendor/qcom/opensource/location/integration_api/"
S = "${WORKDIR}/vendor/qcom/opensource/location/integration_api"

DEPENDS = "loc-socket location-api-msg-proto location-client-api-hdr"
