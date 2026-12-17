package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SyncOff20: ImageVector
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
                moveTo(17.94f, 9f)
                horizontalLineTo(12.3f)
                lineToRelative(0.67f, -2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, -0.28f)
                lineToRelative(-2f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.96f, 0.28f)
                lineTo(12.02f, 10f)
                horizontalLineTo(18f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                horizontalLineToRelative(5.98f)
                lineToRelative(-0.96f, 3.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.96f, 0.28f)
                lineToRelative(2f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, -0.28f)
                lineTo(8.27f, 9f)
                horizontalLineToRelative(-6.2f)
                arcToRelative(8f, 8f, 0f, false, true, 15.87f, 0f)
                close()
            }
        }.build()
        return _SyncOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SyncOff20: ImageVector? = null
