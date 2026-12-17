package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PermDataSetting: ImageVector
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
                moveTo(839f, 795f)
                quadTo(868f, 766f, 868f, 722f)
                quadTo(868f, 678f, 839f, 649f)
                quadTo(810f, 620f, 766f, 620f)
                quadTo(722f, 620f, 693f, 649f)
                quadTo(664f, 678f, 664f, 722f)
                quadTo(664f, 766f, 693f, 795f)
                quadTo(722f, 824f, 766f, 824f)
                quadTo(810f, 824f, 839f, 795f)
                close()
                moveTo(736f, 919f)
                lineTo(731f, 871f)
                quadTo(708f, 864f, 689f, 852.5f)
                quadTo(670f, 841f, 656f, 828f)
                lineTo(614f, 848f)
                lineTo(579f, 794f)
                lineTo(617f, 764f)
                quadTo(612f, 745f, 612f, 722.5f)
                quadTo(612f, 700f, 617f, 681f)
                lineTo(579f, 651f)
                lineTo(614f, 596f)
                lineTo(656f, 616f)
                quadTo(670f, 604f, 689f, 592.5f)
                quadTo(708f, 581f, 731f, 574f)
                lineTo(736f, 525f)
                lineTo(796f, 525f)
                lineTo(802f, 574f)
                quadTo(825f, 581f, 844f, 592.5f)
                quadTo(863f, 604f, 877f, 616f)
                lineTo(919f, 596f)
                lineTo(954f, 651f)
                lineTo(916f, 681f)
                quadTo(921f, 700f, 921f, 722.5f)
                quadTo(921f, 745f, 916f, 764f)
                lineTo(954f, 794f)
                lineTo(919f, 848f)
                lineTo(877f, 828f)
                quadTo(863f, 841f, 844f, 852.5f)
                quadTo(825f, 864f, 802f, 871f)
                lineTo(796f, 919f)
                lineTo(736f, 919f)
                close()
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 490f)
                quadTo(853f, 477f, 824f, 470f)
                quadTo(795f, 463f, 765f, 463f)
                quadTo(657f, 463f, 581.5f, 538.5f)
                quadTo(506f, 614f, 506f, 722f)
                quadTo(506f, 764f, 519.5f, 805.5f)
                quadTo(533f, 847f, 559f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _PermDataSetting!!
    }

@Suppress("ObjectPropertyName")
private var _PermDataSetting: ImageVector? = null
