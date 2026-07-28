SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxc.git;protocol=https;nobranch=1"

SRCREV = "1623d9fc299c03c9d47adb95a884a0309cabf4eb"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Libamxc is a library containing data containers, implemented in ansi C (C99)."
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxc"

FILES_${PN}-dev += "${INCLUDEDIR}/amxc/*.h"
FILES_${PN}-staticdev += "${LIBDIR}/${COMPONENT}.a"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
