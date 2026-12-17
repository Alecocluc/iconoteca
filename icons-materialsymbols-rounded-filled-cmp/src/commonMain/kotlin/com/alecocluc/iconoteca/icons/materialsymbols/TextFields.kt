package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextFields: ImageVector
    get() {
        if (_TextFields != null) {
            return _TextFields!!
        }
        _TextFields = ImageVector.Builder(
            name = "TextFields",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304.5f, 785.42f)
                quadTo(290f, 770.83f, 290f, 750f)
                lineTo(290f, 260f)
                lineTo(130f, 260f)
                quadTo(109.17f, 260f, 94.58f, 245.38f)
                quadTo(80f, 230.76f, 80f, 209.88f)
                quadTo(80f, 189f, 94.58f, 174.5f)
                quadTo(109.17f, 160f, 130f, 160f)
                lineTo(550f, 160f)
                quadTo(570.83f, 160f, 585.42f, 174.62f)
                quadTo(600f, 189.24f, 600f, 210.12f)
                quadTo(600f, 231f, 585.42f, 245.5f)
                quadTo(570.83f, 260f, 550f, 260f)
                lineTo(390f, 260f)
                lineTo(390f, 750f)
                quadTo(390f, 770.83f, 375.38f, 785.42f)
                quadTo(360.76f, 800f, 339.88f, 800f)
                quadTo(319f, 800f, 304.5f, 785.42f)
                close()
                moveTo(664.5f, 785.42f)
                quadTo(650f, 770.83f, 650f, 750f)
                lineTo(650f, 460f)
                lineTo(570f, 460f)
                quadTo(549.17f, 460f, 534.58f, 445.38f)
                quadTo(520f, 430.76f, 520f, 409.88f)
                quadTo(520f, 389f, 534.58f, 374.5f)
                quadTo(549.17f, 360f, 570f, 360f)
                lineTo(830f, 360f)
                quadTo(850.83f, 360f, 865.42f, 374.62f)
                quadTo(880f, 389.24f, 880f, 410.12f)
                quadTo(880f, 431f, 865.42f, 445.5f)
                quadTo(850.83f, 460f, 830f, 460f)
                lineTo(750f, 460f)
                lineTo(750f, 750f)
                quadTo(750f, 770.83f, 735.38f, 785.42f)
                quadTo(720.76f, 800f, 699.88f, 800f)
                quadTo(679f, 800f, 664.5f, 785.42f)
                close()
            }
        }.build()
        return _TextFields!!
    }

@Suppress("ObjectPropertyName")
private var _TextFields: ImageVector? = null
