package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stockpot: ImageVector
    get() {
        if (_Stockpot != null) {
            return _Stockpot!!
        }
        _Stockpot = ImageVector.Builder(
            name = "Stockpot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 800f)
                quadTo(184.17f, 800f, 152.08f, 767.62f)
                quadTo(120f, 735.25f, 120f, 689f)
                lineTo(120f, 301f)
                lineTo(840f, 301f)
                lineTo(840f, 689f)
                quadTo(840f, 735.25f, 807.92f, 767.62f)
                quadTo(775.83f, 800f, 730f, 800f)
                lineTo(230f, 800f)
                close()
                moveTo(120f, 261f)
                lineTo(120f, 200f)
                lineTo(370f, 200f)
                lineTo(370f, 150f)
                quadTo(370f, 137.25f, 378.63f, 128.62f)
                quadTo(387.25f, 120f, 400f, 120f)
                lineTo(560f, 120f)
                quadTo(572.75f, 120f, 581.38f, 128.62f)
                quadTo(590f, 137.25f, 590f, 150f)
                lineTo(590f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 261f)
                lineTo(120f, 261f)
                close()
            }
        }.build()
        return _Stockpot!!
    }

@Suppress("ObjectPropertyName")
private var _Stockpot: ImageVector? = null
