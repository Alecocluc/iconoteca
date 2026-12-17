package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOffline16: ImageVector
    get() {
        if (_PresenceOffline16 != null) {
            return _PresenceOffline16!!
        }
        _PresenceOffline16 = ImageVector.Builder(
            name = "PresenceOffline16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(9.42f, 8f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(8f, 9.42f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(6.58f, 8f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineTo(8f, 6.58f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
                moveTo(0f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcTo(8f, 8f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(8f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
            }
        }.build()
        return _PresenceOffline16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOffline16: ImageVector? = null
