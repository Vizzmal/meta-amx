SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxd.git;protocol=https;nobranch=1"

SRCREV = "bbf17c732e04079b374e45e75f285bd5865fce4f"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Data model C-API"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxd"

DEPENDS += "libamxc libamxp"
RDEPENDS_${PN} += "libamxc libamxp"

FILES_${PN}-dev += "${INCLUDEDIR}/amxd/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
