package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PermDataSetting: ImageVector
    get() {
        if (_PermDataSetting != null) {
            return _PermDataSetting!!
        }
        _PermDataSetting = ImageVector.Builder(
            name = "PermDataSetting",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 490f)
                quadTo(866f, 483f, 851f, 478f)
                quadTo(836f, 473f, 820f, 469f)
                lineTo(820f, 224f)
                lineTo(224f, 820f)
                lineTo(525f, 820f)
                quadTo(532f, 836f, 540f, 851f)
                quadTo(548f, 866f, 559f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(224f, 820f)
                lineTo(820f, 224f)
                lineTo(522f, 522f)
                lineTo(224f, 820f)
                close()
                moveTo(736f, 919f)
                lineTo(731f, 871f)
                quadTo(710f, 865f, 691f, 854f)
                quadTo(672f, 843f, 656f, 828f)
                lineTo(614f, 848f)
                lineTo(579f, 794f)
                lineTo(617f, 764f)
                quadTo(611f, 744f, 611f, 722.5f)
                quadTo(611f, 701f, 617f, 681f)
                lineTo(579f, 651f)
                lineTo(614f, 596f)
                lineTo(656f, 616f)
                quadTo(673f, 602f, 691.5f, 591f)
                quadTo(710f, 580f, 731f, 574f)
                lineTo(736f, 525f)
                lineTo(796f, 525f)
                lineTo(802f, 574f)
                quadTo(823f, 580f, 841.5f, 591f)
                quadTo(860f, 602f, 877f, 616f)
                lineTo(919f, 596f)
                lineTo(954f, 651f)
                lineTo(916f, 681f)
                quadTo(922f, 701f, 922f, 722.5f)
                quadTo(922f, 744f, 916f, 764f)
                lineTo(954f, 794f)
                lineTo(919f, 848f)
                lineTo(877f, 828f)
                quadTo(861f, 843f, 842f, 854f)
                quadTo(823f, 865f, 802f, 871f)
                lineTo(796f, 919f)
                lineTo(736f, 919f)
                close()
                moveTo(838f, 794f)
                quadTo(868f, 764f, 868f, 722f)
                quadTo(868f, 680f, 838f, 650f)
                quadTo(808f, 620f, 766f, 620f)
                quadTo(724f, 620f, 694f, 650f)
                quadTo(664f, 680f, 664f, 722f)
                quadTo(664f, 764f, 694f, 794f)
                quadTo(724f, 824f, 766f, 824f)
                quadTo(808f, 824f, 838f, 794f)
                close()
            }
        }.build()
        return _PermDataSetting!!
    }

@Suppress("ObjectPropertyName")
private var _PermDataSetting: ImageVector? = null
