package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SyncOff16: ImageVector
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
                arcTo(6f, 6f, 0f, true, true, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineTo(9.94f)
                lineToRelative(-0.97f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, -0.34f)
                lineToRelative(2f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0.34f)
                lineTo(10.3f, 7f)
                horizontalLineToRelative(2.6f)
                arcToRelative(5f, 5f, 0f, false, false, -9.8f, 0f)
                horizontalLineToRelative(3.14f)
                lineToRelative(0.79f, -2.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0.34f)
                lineToRelative(-2f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, -0.34f)
                lineTo(5.88f, 8f)
                horizontalLineTo(3f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
            }
        }.build()
        return _SyncOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SyncOff16: ImageVector? = null
