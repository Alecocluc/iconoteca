package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Lyrics: ImageVector
    get() {
        if (_Lyrics != null) {
            return _Lyrics!!
        }
        _Lyrics = ImageVector.Builder(
            name = "Lyrics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(620f, 80f)
                quadTo(644.75f, 80f, 662.38f, 97.62f)
                quadTo(680f, 115.25f, 680f, 140f)
                lineTo(680f, 199f)
                quadTo(663f, 208f, 647.64f, 220f)
                quadTo(632.29f, 232f, 620f, 247f)
                lineTo(620f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 736f)
                lineTo(214f, 660f)
                lineTo(620f, 660f)
                lineTo(620f, 473f)
                quadTo(632.29f, 488f, 647.64f, 500f)
                quadTo(663f, 512f, 680f, 521f)
                lineTo(680f, 660f)
                quadTo(680f, 684.75f, 662.38f, 702.37f)
                quadTo(644.75f, 720f, 620f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(240f, 550f)
                lineTo(400f, 550f)
                lineTo(400f, 490f)
                lineTo(240f, 490f)
                lineTo(240f, 550f)
                close()
                moveTo(759.88f, 470f)
                quadTo(714f, 470f, 682f, 437.88f)
                quadTo(650f, 405.76f, 650f, 359.88f)
                quadTo(650f, 314f, 682.06f, 282f)
                quadTo(714.12f, 250f, 759.92f, 250f)
                quadTo(770f, 250f, 782.5f, 253f)
                quadTo(795f, 256f, 810f, 261f)
                lineTo(810f, 40f)
                lineTo(960f, 40f)
                lineTo(960f, 100f)
                lineTo(870f, 100f)
                lineTo(870f, 360f)
                quadTo(870f, 405.83f, 837.88f, 437.92f)
                quadTo(805.76f, 470f, 759.88f, 470f)
                close()
                moveTo(240f, 430f)
                lineTo(520f, 430f)
                lineTo(520f, 370f)
                lineTo(240f, 370f)
                lineTo(240f, 430f)
                close()
                moveTo(240f, 310f)
                lineTo(520f, 310f)
                lineTo(520f, 250f)
                lineTo(240f, 250f)
                lineTo(240f, 310f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _Lyrics!!
    }

@Suppress("ObjectPropertyName")
private var _Lyrics: ImageVector? = null
