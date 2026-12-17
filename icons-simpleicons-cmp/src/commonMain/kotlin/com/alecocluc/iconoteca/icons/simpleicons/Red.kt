package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Red: ImageVector
    get() {
        if (_Red != null) {
            return _Red!!
        }
        _Red = ImageVector.Builder(
            name = "Red",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.679f)
                verticalLineTo(0f)
                lineTo(8.655f, 4.945f)
                close()
                moveToRelative(0f, 1.976f)
                verticalLineToRelative(6.69f)
                lineToRelative(7.673f, -4f)
                lineTo(16.327f, 6.4f)
                close()
                moveToRelative(0f, -1.976f)
                lineToRelative(3.345f, -1.734f)
                lineTo(12f, 0f)
                close()
                moveToRelative(8.655f, 6.133f)
                lineTo(12f, 17.322f)
                verticalLineTo(24f)
                lineToRelative(12f, -6.242f)
                close()
                moveTo(12f, 24f)
                verticalLineToRelative(-6.679f)
                lineToRelative(-8.655f, -4.509f)
                lineTo(0f, 17.758f)
                close()
                moveTo(4.327f, 11.345f)
                lineToRelative(7.673f, 4f)
                verticalLineToRelative(-6.69f)
                lineTo(7.673f, 6.4f)
                close()
            }
        }.build()
        return _Red!!
    }

@Suppress("ObjectPropertyName")
private var _Red: ImageVector? = null
