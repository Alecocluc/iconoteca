package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertSnooze20: ImageVector
    get() {
        if (_AlertSnooze20 != null) {
            return _AlertSnooze20!!
        }
        _AlertSnooze20 = ImageVector.Builder(
            name = "AlertSnooze20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 11.5f)
                verticalLineTo(8.05f)
                arcToRelative(5f, 5f, 0f, false, true, 6.36f, -4.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.27f, -0.96f)
                arcTo(6f, 6f, 0f, false, false, 4f, 8f)
                verticalLineToRelative(3.4f)
                lineToRelative(-0.92f, 2.22f)
                arcTo(1f, 1f, 0f, false, false, 4f, 15f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 0.92f, -1.38f)
                lineTo(16f, 11.4f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.07f, 0.01f, 0.13f, 0.04f, 0.2f)
                lineTo(16f, 14f)
                horizontalLineTo(4f)
                lineToRelative(0.96f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.2f)
                close()
                moveTo(8.5f, 15f)
                horizontalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(14f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.38f, 0f, 0.6f, 0.4f, 0.45f, 0.71f)
                lineToRelative(-0.04f, 0.08f)
                lineTo(14.96f, 7f)
                horizontalLineToRelative(2.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(0.04f, -0.08f)
                lineTo(16.54f, 3f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(14f)
                close()
                moveTo(9.5f, 6f)
                horizontalLineTo(12f)
                curveToRelative(0.4f, 0f, 0.62f, 0.43f, 0.43f, 0.75f)
                lineToRelative(-0.04f, 0.07f)
                lineTo(10.57f, 9f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineToRelative(0.05f, -0.07f)
                lineTo(10.93f, 7f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _AlertSnooze20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze20: ImageVector? = null
