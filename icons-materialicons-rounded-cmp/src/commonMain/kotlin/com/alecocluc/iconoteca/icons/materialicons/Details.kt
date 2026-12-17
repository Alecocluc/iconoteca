package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Details: ImageVector
    get() {
        if (_Details != null) {
            return _Details!!
        }
        _Details = ImageVector.Builder(
            name = "Details",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.13f, 4.57f)
                lineToRelative(-8.3f, 14.94f)
                curveToRelative(-0.37f, 0.67f, 0.11f, 1.49f, 0.87f, 1.49f)
                horizontalLineToRelative(16.6f)
                curveToRelative(0.76f, 0f, 1.24f, -0.82f, 0.87f, -1.49f)
                lineToRelative(-8.3f, -14.94f)
                arcToRelative(0.997f, 0.997f, 0f, false, false, -1.74f, 0f)
                close()
                moveTo(13f, 8.92f)
                lineTo(18.6f, 19f)
                horizontalLineTo(13f)
                verticalLineTo(8.92f)
                close()
                moveToRelative(-2f, 0f)
                verticalLineTo(19f)
                horizontalLineTo(5.4f)
                lineTo(11f, 8.92f)
                close()
            }
        }.build()
        return _Details!!
    }

@Suppress("ObjectPropertyName")
private var _Details: ImageVector? = null
