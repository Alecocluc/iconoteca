package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TakeoutDining: ImageVector
    get() {
        if (_TakeoutDining != null) {
            return _TakeoutDining!!
        }
        _TakeoutDining = ImageVector.Builder(
            name = "TakeoutDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 395f)
                lineTo(80f, 277f)
                lineTo(123f, 234f)
                lineTo(215f, 329f)
                lineTo(210f, 278f)
                lineTo(366f, 120f)
                lineTo(594f, 120f)
                lineTo(750f, 278f)
                lineTo(745f, 329f)
                lineTo(837f, 234f)
                lineTo(880f, 277f)
                lineTo(768f, 395f)
                lineTo(192f, 395f)
                close()
                moveTo(248f, 800f)
                lineTo(220f, 424f)
                lineTo(740f, 424f)
                lineTo(712f, 800f)
                lineTo(248f, 800f)
                close()
            }
        }.build()
        return _TakeoutDining!!
    }

@Suppress("ObjectPropertyName")
private var _TakeoutDining: ImageVector? = null
