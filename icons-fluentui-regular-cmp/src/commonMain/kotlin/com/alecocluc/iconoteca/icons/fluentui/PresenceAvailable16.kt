package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAvailable16: ImageVector
    get() {
        if (_PresenceAvailable16 != null) {
            return _PresenceAvailable16!!
        }
        _PresenceAvailable16 = ImageVector.Builder(
            name = "PresenceAvailable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.7f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(7f, 8.58f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(4f, -4f)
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
        return _PresenceAvailable16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAvailable16: ImageVector? = null
