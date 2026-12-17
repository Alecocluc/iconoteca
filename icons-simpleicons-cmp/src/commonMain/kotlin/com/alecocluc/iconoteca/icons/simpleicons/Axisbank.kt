package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Axisbank: ImageVector
    get() {
        if (_Axisbank != null) {
            return _Axisbank!!
        }
        _Axisbank = ImageVector.Builder(
            name = "Axisbank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.978f, 1.596f)
                lineTo(0f, 22.404f)
                horizontalLineToRelative(7.453f)
                lineToRelative(8.265f, -14.369f)
                close()
                moveToRelative(0.027f, 12.896f)
                lineToRelative(4.533f, 7.903f)
                horizontalLineTo(24f)
                lineToRelative(-4.533f, -7.903f)
                close()
            }
        }.build()
        return _Axisbank!!
    }

@Suppress("ObjectPropertyName")
private var _Axisbank: ImageVector? = null
