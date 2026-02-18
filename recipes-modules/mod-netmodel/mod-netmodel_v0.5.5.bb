SRC_URI = "git://gitlab.com/prpl-foundation/components/netmodel/modules/mod-netmodel.git;protocol=https;nobranch=1"

SRCREV = "2f12761096fa064eb0cbabbac84af7fc72cef821"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Module to populate NetModel"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "mod-netmodel"

DEPENDS += "libamxc libamxp libamxb libamxo libsahtrace libnetmodel"

FILES_${PN} += "${libdir}/amx/modules/${COMPONENT}${SOLIBSDEV}"
FILES_${PN} += "${libdir}/amx/modules/${COMPONENT}${SOLIBS}"

INSANE_SKIP:${PN} += "dev-so"
