package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Bungalow: ImageVector
    get() {
        if (_Bungalow != null) {
            return _Bungalow!!
        }
        _Bungalow = ImageVector.Builder(
            name = "Bungalow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 840f)
                lineTo(280f, 554f)
                lineTo(219f, 651f)
                lineTo(168f, 620f)
                lineTo(480f, 120f)
                lineTo(792f, 620f)
                lineTo(741f, 651f)
                lineTo(680f, 554f)
                lineTo(680f, 840f)
                lineTo(280f, 840f)
                close()
                moveTo(340f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 458f)
                lineTo(480f, 234f)
                lineTo(340f, 458f)
                lineTo(340f, 780f)
                close()
                moveTo(450f, 550f)
                lineTo(450f, 490f)
                lineTo(510f, 490f)
                lineTo(510f, 550f)
                lineTo(450f, 550f)
                close()
                moveTo(340f, 780f)
                lineTo(620f, 780f)
                lineTo(340f, 780f)
                close()
            }
        }.build()
        return _Bungalow!!
    }

@Suppress("ObjectPropertyName")
private var _Bungalow: ImageVector? = null
