package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SyncOff20: ImageVector
    get() {
        if (_SyncOff20 != null) {
            return _SyncOff20!!
        }
        _SyncOff20 = ImageVector.Builder(
            name = "SyncOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6f)
                horizontalLineToRelative(5.2f)
                lineToRelative(0.75f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.96f, 0.28f)
                lineToRelative(-2f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.96f, -0.28f)
                lineTo(7.98f, 10f)
                horizontalLineTo(3f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                horizontalLineToRelative(-4.98f)
                lineToRelative(-1.04f, 3.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.96f, -0.28f)
                lineToRelative(2f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.96f, 0.28f)
                lineTo(12.31f, 9f)
                horizontalLineToRelative(4.62f)
                arcTo(7f, 7f, 0f, false, false, 10f, 3f)
                close()
            }
        }.build()
        return _SyncOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SyncOff20: ImageVector? = null
