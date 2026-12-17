package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertSnooze12: ImageVector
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
                moveTo(6.09f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7.5f, 3f)
                lineTo(6.3f, 4.6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7.5f, 7f)
                horizontalLineToRelative(2.8f)
                lineToRelative(0.65f, 1.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, 0.72f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.72f)
                lineTo(2f, 6.38f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, true, 4.09f, -4f)
                close()
                moveToRelative(-2.03f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, 3.88f, 0f)
                horizontalLineTo(4.06f)
                close()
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
            }
        }.build()
        return _AlertSnooze12!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze12: ImageVector? = null
