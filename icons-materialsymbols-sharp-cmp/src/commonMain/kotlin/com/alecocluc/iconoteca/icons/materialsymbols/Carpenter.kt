package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Carpenter: ImageVector
    get() {
        if (_Carpenter != null) {
            return _Carpenter!!
        }
        _Carpenter = ImageVector.Builder(
            name = "Carpenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(573f, 903f)
                lineTo(407f, 737f)
                lineTo(462f, 682f)
                lineTo(123f, 203f)
                lineTo(266f, 60f)
                lineTo(841f, 634f)
                lineTo(573f, 903f)
                close()
                moveTo(506f, 640f)
                lineTo(632f, 513f)
                lineTo(266f, 145f)
                lineTo(201f, 210f)
                lineTo(506f, 640f)
                close()
                moveTo(572f, 819f)
                lineTo(757f, 634f)
                lineTo(676f, 554f)
                lineTo(492f, 739f)
                lineTo(572f, 819f)
                close()
                moveTo(506f, 640f)
                lineTo(632f, 513f)
                lineTo(506f, 640f)
                close()
            }
        }.build()
        return _Carpenter!!
    }

@Suppress("ObjectPropertyName")
private var _Carpenter: ImageVector? = null
