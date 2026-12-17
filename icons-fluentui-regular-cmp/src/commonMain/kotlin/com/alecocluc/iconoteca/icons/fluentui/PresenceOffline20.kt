package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOffline20: ImageVector
    get() {
        if (_PresenceOffline20 != null) {
            return _PresenceOffline20!!
        }
        _PresenceOffline20 = ImageVector.Builder(
            name = "PresenceOffline20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.7f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(11.42f, 10f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(10f, 11.42f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(8.58f, 10f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineTo(10f, 8.58f)
                lineToRelative(2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
                moveTo(0f, 10f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(10f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _PresenceOffline20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOffline20: ImageVector? = null
