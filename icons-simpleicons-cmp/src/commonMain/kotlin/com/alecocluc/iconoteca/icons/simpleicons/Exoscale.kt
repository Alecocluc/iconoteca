package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Exoscale: ImageVector
    get() {
        if (_Exoscale != null) {
            return _Exoscale!!
        }
        _Exoscale = ImageVector.Builder(
            name = "Exoscale",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1.608f)
                lineTo(0f, 22.392f)
                horizontalLineToRelative(1.665f)
                lineTo(12f, 4.593f)
                verticalLineToRelative(2.929f)
                lineToRelative(-8.612f, 14.87f)
                horizontalLineTo(5.11f)
                lineTo(12f, 10.507f)
                verticalLineToRelative(2.986f)
                lineToRelative(-5.167f, 8.9f)
                horizontalLineToRelative(1.722f)
                lineTo(12f, 16.477f)
                verticalLineToRelative(2.929f)
                lineToRelative(-1.722f, 2.985f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _Exoscale!!
    }

@Suppress("ObjectPropertyName")
private var _Exoscale: ImageVector? = null
