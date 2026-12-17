package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Splitscreen: ImageVector
    get() {
        if (_Splitscreen != null) {
            return _Splitscreen!!
        }
        _Splitscreen = ImageVector.Builder(
            name = "Splitscreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 427f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 427f)
                lineTo(120f, 427f)
                close()
                moveTo(180f, 367f)
                lineTo(780f, 367f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 367f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 532f)
                lineTo(840f, 532f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 592f)
                lineTo(180f, 592f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 367f)
                lineTo(180f, 180f)
                lineTo(180f, 367f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 592f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Splitscreen!!
    }

@Suppress("ObjectPropertyName")
private var _Splitscreen: ImageVector? = null
