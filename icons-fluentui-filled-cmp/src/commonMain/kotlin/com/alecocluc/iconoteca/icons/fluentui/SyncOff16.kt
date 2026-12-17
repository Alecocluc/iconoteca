package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SyncOff16: ImageVector
    get() {
        if (_SyncOff16 != null) {
            return _SyncOff16!!
        }
        _SyncOff16 = ImageVector.Builder(
            name = "SyncOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                horizontalLineToRelative(3.88f)
                lineToRelative(-0.85f, 2.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.34f)
                lineToRelative(2f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.94f, -0.34f)
                lineTo(6.24f, 7f)
                horizontalLineTo(2.08f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                horizontalLineTo(10.3f)
                lineToRelative(0.67f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.94f, -0.34f)
                lineToRelative(-2f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.34f)
                lineTo(9.94f, 8f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _SyncOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SyncOff16: ImageVector? = null
