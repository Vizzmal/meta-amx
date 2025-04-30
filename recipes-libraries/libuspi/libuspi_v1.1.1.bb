SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libuspi.git;protocol=https;nobranch=1"

SRCREV = "b4fbae32f9aa54999fce2bc37146dd675d532d21"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "USP IMTP management library"
LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "libuspi"

DEPENDS += "libamxc libamxp libamxd libamxb libsahtrace libimtp libusp"

FILES_${PN}-dev += "${INCLUDEDIR}/uspi/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
