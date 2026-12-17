package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HomeMax: ImageVector
    get() {
        if (_HomeMax != null) {
            return _HomeMax!!
        }
        _HomeMax = ImageVector.Builder(
            name = "HomeMax",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 770f)
                lineTo(180f, 770f)
                quadTo(121f, 770f, 80.5f, 729.5f)
                quadTo(40f, 689f, 40f, 630f)
                lineTo(40f, 340f)
                quadTo(40f, 281f, 80.5f, 240.5f)
                quadTo(121f, 200f, 180f, 200f)
                lineTo(780f, 200f)
                quadTo(839f, 200f, 879.5f, 240.5f)
                quadTo(920f, 281f, 920f, 340f)
                lineTo(920f, 630f)
                quadTo(920f, 689f, 879.5f, 729.5f)
                quadTo(839f, 770f, 780f, 770f)
                lineTo(680f, 770f)
                quadTo(680f, 783f, 671.5f, 791.5f)
                quadTo(663f, 800f, 650f, 800f)
                lineTo(310f, 800f)
                quadTo(297f, 800f, 288.5f, 791.5f)
                quadTo(280f, 783f, 280f, 770f)
                close()
            }
        }.build()
        return _HomeMax!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMax: ImageVector? = null
