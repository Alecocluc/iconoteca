package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceUnknown12: ImageVector
    get() {
        if (_PresenceUnknown12 != null) {
            return _PresenceUnknown12!!
        }
        _PresenceUnknown12 = ImageVector.Builder(
            name = "PresenceUnknown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveTo(0f, 6f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _PresenceUnknown12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceUnknown12: ImageVector? = null
