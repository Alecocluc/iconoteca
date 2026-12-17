package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeleteOff20: ImageVector
    get() {
        if (_DeleteOff20 != null) {
            return _DeleteOff20!!
        }
        _DeleteOff20 = ImageVector.Builder(
            name = "DeleteOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.3f, 4f)
                lineTo(2.14f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcTo(3f, 3f, 0f, false, true, 12.27f, 18f)
                horizontalLineTo(7.73f)
                arcToRelative(3f, 3f, 0f, false, true, -2.98f, -2.66f)
                lineTo(3.55f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.8f)
                close()
                moveToRelative(10.99f, 11f)
                lineTo(12f, 12.7f)
                verticalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.3f)
                lineToRelative(-2f, -2f)
                verticalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8.7f)
                lineTo(4.6f, 5.3f)
                lineToRelative(1.14f, 9.93f)
                arcTo(2f, 2f, 0f, false, false, 7.73f, 17f)
                horizontalLineToRelative(4.54f)
                arcToRelative(2f, 2f, 0f, false, false, 1.99f, -1.77f)
                lineToRelative(0.03f, -0.24f)
                close()
                moveTo(11f, 8.87f)
                lineToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.88f)
                close()
                moveTo(15.44f, 5f)
                lineToRelative(-0.86f, 7.46f)
                lineToRelative(0.9f, 0.9f)
                lineToRelative(0.97f, -8.36f)
                horizontalLineToRelative(1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                horizontalLineTo(6.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(8.32f)
                close()
                moveTo(11.5f, 4f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                close()
            }
        }.build()
        return _DeleteOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteOff20: ImageVector? = null
