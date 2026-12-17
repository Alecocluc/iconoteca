package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocalBar: ImageVector
    get() {
        if (_LocalBar != null) {
            return _LocalBar!!
        }
        _LocalBar = ImageVector.Builder(
            name = "LocalBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.23f, 9f)
                lineTo(12f, 12.11f)
                lineTo(14.77f, 9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                lineToRelative(8f, 9f)
                verticalLineToRelative(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                lineToRelative(8f, -9f)
                close()
                moveTo(5.66f, 5f)
                horizontalLineToRelative(12.69f)
                lineToRelative(-1.78f, 2f)
                horizontalLineTo(7.43f)
                lineTo(5.66f, 5f)
                close()
                moveTo(12f, 12.11f)
                lineTo(9.23f, 9f)
                horizontalLineToRelative(5.54f)
                lineTo(12f, 12.11f)
                close()
            }
        }.build()
        return _LocalBar!!
    }

@Suppress("ObjectPropertyName")
private var _LocalBar: ImageVector? = null
