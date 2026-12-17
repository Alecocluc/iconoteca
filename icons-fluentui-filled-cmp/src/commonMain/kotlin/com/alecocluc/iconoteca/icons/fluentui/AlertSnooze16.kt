package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertSnooze16: ImageVector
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
                moveTo(10.5f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, 0.79f)
                lineTo(11.96f, 6f)
                horizontalLineToRelative(2.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, -0.79f)
                lineTo(13.54f, 2f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(6f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, 0.82f)
                lineTo(7.57f, 8f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.82f)
                lineTo(7.93f, 6f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(4.34f, -0.67f)
                lineToRelative(0.97f, -1.38f)
                arcTo(4.49f, 4.49f, 0f, false, false, 3.5f, 6.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(8f)
                horizontalLineTo(11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 10f)
                horizontalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.15f, -2.46f)
                lineToRelative(0.55f, -0.66f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineTo(9f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                close()
                moveTo(8f, 14.5f)
                arcTo(2f, 2f, 0f, false, true, 6.06f, 13f)
                horizontalLineToRelative(3.88f)
                arcTo(2f, 2f, 0f, false, true, 8f, 14.5f)
                close()
            }
        }.build()
        return _AlertSnooze16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze16: ImageVector? = null
