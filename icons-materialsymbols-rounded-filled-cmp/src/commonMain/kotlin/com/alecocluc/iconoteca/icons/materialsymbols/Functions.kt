package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Functions: ImageVector
    get() {
        if (_Functions != null) {
            return _Functions!!
        }
        _Functions = ImageVector.Builder(
            name = "Functions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(515f, 480f)
                lineTo(250f, 232f)
                quadTo(245.38f, 227.3f, 242.69f, 221.43f)
                quadTo(240f, 215.57f, 240f, 209.3f)
                lineTo(240f, 191.3f)
                quadTo(240f, 178f, 248.91f, 169f)
                quadTo(257.83f, 160f, 271f, 160f)
                lineTo(670f, 160f)
                quadTo(690.83f, 160f, 705.42f, 174.62f)
                quadTo(720f, 189.24f, 720f, 210.12f)
                quadTo(720f, 231f, 705.42f, 245.5f)
                quadTo(690.83f, 260f, 670f, 260f)
                lineTo(396f, 260f)
                lineTo(608f, 458f)
                quadTo(618f, 467.13f, 618f, 480.07f)
                quadTo(618f, 493f, 608f, 502f)
                lineTo(396f, 700f)
                lineTo(670f, 700f)
                quadTo(690.83f, 700f, 705.42f, 714.62f)
                quadTo(720f, 729.24f, 720f, 750.12f)
                quadTo(720f, 771f, 705.42f, 785.5f)
                quadTo(690.83f, 800f, 670f, 800f)
                lineTo(263f, 800f)
                quadTo(253.48f, 800f, 246.74f, 793.28f)
                quadTo(240f, 786.55f, 240f, 777.06f)
                lineTo(240f, 747f)
                quadTo(240f, 742.06f, 241.5f, 737.53f)
                quadTo(243f, 733f, 247f, 730f)
                lineTo(515f, 480f)
                close()
            }
        }.build()
        return _Functions!!
    }

@Suppress("ObjectPropertyName")
private var _Functions: ImageVector? = null
