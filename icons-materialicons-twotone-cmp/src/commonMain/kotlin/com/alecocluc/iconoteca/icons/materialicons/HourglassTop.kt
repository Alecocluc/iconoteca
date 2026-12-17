package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HourglassTop: ImageVector
    get() {
        if (_HourglassTop != null) {
            return _HourglassTop!!
        }
        _HourglassTop = ImageVector.Builder(
            name = "HourglassTop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8f, 7.5f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8f, 7.5f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(6f)
                lineToRelative(4f, 4f)
                lineToRelative(-3.99f, 4.01f)
                lineTo(6f, 22f)
                horizontalLineToRelative(12f)
                lineToRelative(-0.01f, -5.99f)
                lineTo(14f, 12f)
                lineToRelative(4f, -3.99f)
                verticalLineTo(2f)
                close()
                moveToRelative(-2f, 14.5f)
                verticalLineTo(20f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3.5f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                close()
                moveToRelative(0f, -9f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _HourglassTop!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassTop: ImageVector? = null
