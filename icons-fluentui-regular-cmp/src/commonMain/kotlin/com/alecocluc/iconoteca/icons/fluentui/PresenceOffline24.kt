package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOffline24: ImageVector
    get() {
        if (_PresenceOffline24 != null) {
            return _PresenceOffline24!!
        }
        _PresenceOffline24 = ImageVector.Builder(
            name = "PresenceOffline24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.06f, 7.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineTo(14.12f, 12f)
                lineToRelative(1.94f, 1.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineTo(12f, 14.12f)
                lineToRelative(-1.94f, 1.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineTo(9.88f, 12f)
                lineToRelative(-1.94f, -1.94f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.12f, -2.12f)
                lineTo(12f, 9.88f)
                lineToRelative(1.94f, -1.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
                moveTo(0f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(12f, -9f)
                arcToRelative(9f, 9f, 0f, true, false, 0f, 18f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, -18f)
                close()
            }
        }.build()
        return _PresenceOffline24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOffline24: ImageVector? = null
