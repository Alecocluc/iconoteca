package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Details: ImageVector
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
                fillAlpha = 0.3f,
            ) {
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
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                lineTo(2f, 21f)
                horizontalLineToRelative(20f)
                lineTo(12f, 3f)
                close()
                moveToRelative(1f, 5.92f)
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
