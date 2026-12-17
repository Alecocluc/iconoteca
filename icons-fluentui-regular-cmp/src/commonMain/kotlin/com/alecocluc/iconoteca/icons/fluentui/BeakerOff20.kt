package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BeakerOff20: ImageVector
    get() {
        if (_BeakerOff20 != null) {
            return _BeakerOff20!!
        }
        _BeakerOff20 = ImageVector.Builder(
            name = "BeakerOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.99f, 7.7f)
                verticalLineToRelative(0.99f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.41f, 1.66f)
                lineToRelative(-2.4f, 4.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                curveToRelative(0.5f, 0f, 0.93f, -0.24f, 1.2f, -0.6f)
                lineToRelative(1.45f, 1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(12.12f, 13.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.33f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, -0.74f)
                lineTo(6.28f, 13f)
                horizontalLineToRelative(6.01f)
                lineToRelative(2.68f, 2.67f)
                close()
                moveTo(11.29f, 12f)
                horizontalLineTo(6.82f)
                lineToRelative(0.64f, -1.18f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0.53f, -2.12f)
                lineToRelative(3.3f, 3.3f)
                close()
                moveTo(12f, 8.68f)
                curveToRelative(0f, 0.5f, 0.08f, 0.98f, 0.24f, 1.44f)
                lineToRelative(2.3f, 2.3f)
                lineToRelative(-1.12f, -2.08f)
                arcTo(3.5f, 3.5f, 0f, false, true, 13f, 8.68f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.4f)
                lineToRelative(0.61f, 0.6f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.87f)
                lineToRelative(1f, 1f)
                verticalLineTo(4f)
                horizontalLineTo(12f)
                verticalLineToRelative(4.68f)
                close()
            }
        }.build()
        return _BeakerOff20!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerOff20: ImageVector? = null
