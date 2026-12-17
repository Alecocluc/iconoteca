package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertSnooze16: ImageVector
    get() {
        if (_AlertSnooze16 != null) {
            return _AlertSnooze16!!
        }
        _AlertSnooze16 = ImageVector.Builder(
            name = "AlertSnooze16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.54f)
                lineToRelative(-2.95f, 4.21f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11f, 7f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-2.54f)
                lineToRelative(2.95f, -4.21f)
                arcTo(0.5f, 0.5f, 0f, false, false, 14.5f, 1f)
                horizontalLineTo(11f)
                close()
                moveTo(6.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.43f)
                lineTo(6.12f, 8.18f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6.5f, 9f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.57f)
                lineToRelative(1.81f, -2.18f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 5f)
                horizontalLineTo(6.5f)
                close()
                moveTo(8f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.19f)
                lineTo(3.74f, 11f)
                horizontalLineToRelative(8.52f)
                lineToRelative(-0.72f, -1.81f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11.5f, 9f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.4f)
                lineToRelative(0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, true, 13f, 12f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, -0.69f)
                lineToRelative(0.96f, -2.4f)
                verticalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.19f, -4.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.38f, 0.92f)
                curveTo(8.91f, 3.1f, 8.47f, 3f, 8f, 3f)
                close()
                moveToRelative(-1f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _AlertSnooze16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze16: ImageVector? = null
