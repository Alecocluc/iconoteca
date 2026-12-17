package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Road: ImageVector
    get() {
        if (_Road != null) {
            return _Road!!
        }
        _Road = ImageVector.Builder(
            name = "Road",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 639f)
                lineTo(510f, 639f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(740f, 800f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 800f)
                lineTo(740f, 800f)
                close()
                moveTo(450f, 559f)
                lineTo(450f, 400f)
                lineTo(510f, 400f)
                lineTo(510f, 559f)
                lineTo(450f, 559f)
                close()
                moveTo(450f, 320f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                close()
            }
        }.build()
        return _Road!!
    }

@Suppress("ObjectPropertyName")
private var _Road: ImageVector? = null
