package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceUnknown24: ImageVector
    get() {
        if (_PresenceUnknown24 != null) {
            return _PresenceUnknown24!!
        }
        _PresenceUnknown24 = ImageVector.Builder(
            name = "PresenceUnknown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                arcToRelative(9f, 9f, 0f, true, false, 0f, 18f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, -18f)
                close()
                moveTo(0f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _PresenceUnknown24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceUnknown24: ImageVector? = null
