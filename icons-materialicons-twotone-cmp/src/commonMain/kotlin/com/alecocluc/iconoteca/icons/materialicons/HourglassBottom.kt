package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HourglassBottom: ImageVector
    get() {
        if (_HourglassBottom != null) {
            return _HourglassBottom!!
        }
        _HourglassBottom = ImageVector.Builder(
            name = "HourglassBottom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(16f, 16.5f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                verticalLineTo(20f)
                horizontalLineToRelative(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(16f, 16.5f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                verticalLineTo(20f)
                horizontalLineToRelative(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 22f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-6f)
                lineToRelative(-4f, -4f)
                lineToRelative(3.99f, -4.01f)
                lineTo(18f, 2f)
                horizontalLineTo(6f)
                lineToRelative(0.01f, 5.99f)
                lineTo(10f, 12f)
                lineToRelative(-4f, 3.99f)
                verticalLineTo(22f)
                close()
                moveTo(8f, 7.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.5f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(0f, 9f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                verticalLineTo(20f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _HourglassBottom!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassBottom: ImageVector? = null
