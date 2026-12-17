package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertSnooze12: ImageVector
    get() {
        if (_AlertSnooze12 != null) {
            return _AlertSnooze12!!
        }
        _AlertSnooze12 = ImageVector.Builder(
            name = "AlertSnooze12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                lineTo(7.1f, 5.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, 0.8f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                lineToRelative(2.4f, -3.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.8f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(2.48f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.72f)
                lineTo(9.7f, 8f)
                horizontalLineTo(2.31f)
                lineToRelative(0.64f, -1.28f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 6.5f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.57f, -2.97f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.14f, -0.99f)
                arcTo(4f, 4f, 0f, false, false, 2f, 5f)
                verticalLineToRelative(1.38f)
                lineToRelative(-0.95f, 1.9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1.5f, 9f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.72f)
                lineToRelative(-0.5f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.28f)
                horizontalLineToRelative(-0.04f)
                close()
                moveTo(5f, 9f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                close()
            }
        }.build()
        return _AlertSnooze12!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze12: ImageVector? = null
