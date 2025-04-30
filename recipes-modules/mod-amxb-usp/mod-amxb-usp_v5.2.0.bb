SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/modules/amxb_backends/amxb_usp.git;protocol=https;nobranch=1"

SRCREV = "d1a68bd378df948a3f062e68a0adbef27a4514f2"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "USP Backend"
LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "mod-amxb-usp"

DEPENDS += "libamxc libamxb libamxd libamxo libusp libuspi libimtp"

FILES_${PN} += "/usr/bin/mods/usp/${COMPONENT}.so"
FILES_${PN} += "${LIBDIR}/libamxb_usp${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/libamxb_usp${SOLIBSDEV}"
