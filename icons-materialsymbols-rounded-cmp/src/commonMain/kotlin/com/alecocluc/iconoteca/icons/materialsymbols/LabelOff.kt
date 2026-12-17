package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LabelOff: ImageVector
    get() {
        if (_LabelOff != null) {
            return _LabelOff!!
        }
        _LabelOff = ImageVector.Builder(
            name = "LabelOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(747f, 660f)
                lineTo(704f, 617f)
                lineTo(806f, 480f)
                lineTo(611f, 220f)
                lineTo(307f, 220f)
                lineTo(247f, 160f)
                lineTo(611f, 160f)
                quadTo(625.25f, 160f, 638f, 166.37f)
                quadTo(650.75f, 172.75f, 659f, 184f)
                lineTo(854f, 444f)
                quadTo(866f, 459.68f, 866f, 479.84f)
                quadTo(866f, 500f, 854f, 516f)
                lineTo(747f, 660f)
                close()
                moveTo(140f, 740f)
                lineTo(629f, 740f)
                lineTo(140f, 251f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 213.03f, 81.5f, 207.02f)
                quadTo(83f, 201f, 85f, 196f)
                lineTo(7f, 118f)
                quadTo(-2f, 109f, -1.5f, 97f)
                quadTo(-1f, 85f, 8f, 76f)
                quadTo(17f, 67f, 29f, 67f)
                quadTo(41f, 67f, 50f, 76f)
                lineTo(889f, 915f)
                quadTo(898f, 924f, 897.5f, 936f)
                quadTo(897f, 948f, 887.61f, 956.87f)
                quadTo(879f, 965f, 867f, 965f)
                quadTo(855f, 965f, 846f, 957f)
                lineTo(660f, 776f)
                quadTo(652f, 787f, 639f, 793.5f)
                quadTo(626f, 800f, 612f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(385f, 495f)
                close()
                moveTo(557f, 418f)
                close()
            }
        }.build()
        return _LabelOff!!
    }

@Suppress("ObjectPropertyName")
private var _LabelOff: ImageVector? = null
