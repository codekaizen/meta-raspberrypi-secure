SUMMARY = "copy-fail-CVE-2026-31431"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/theori-io/copy-fail-CVE-2026-31431.git;protocol=https;branch=main"
SRCREV = "09e97bd8f1aa3868b720a7a12a60b1c365798e06"

S = "${WORKDIR}/git"

RDEPENDS:${PN} = "python3-core"

do_compile[noexec] = "1"

do_install() {

    install -d ${D}${bindir}
    install -m 0755 ${S}/copy_fail_exp.py ${D}${bindir}/copy-fail-exp-cve-2026-31431
}

FILES:${PN} = "${bindir}/copy-fail-exp-cve-2026-31431"
