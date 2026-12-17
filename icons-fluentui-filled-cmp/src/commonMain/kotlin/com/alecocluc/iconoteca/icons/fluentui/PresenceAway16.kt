package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAway16: ImageVector
    get() {
        if (_PresenceAway16 != null) {
            return _PresenceAway16!!
        }
        _PresenceAway16 = ImageVector.Builder(
            name = "PresenceAway16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 16f)
                arcTo(8f, 8f, 0f, true, false, 8f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(0.5f, -11.5f)
                verticalLineToRelative(3.02f)
                lineToRelative(2.12f, 1.7f)
                arcToRelative(1f, 1f, 0f, true, true, -1.24f, 1.56f)
                lineToRelative(-2.5f, -2f)
                arcTo(1f, 1f, 0f, false, true, 6.5f, 8f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PresenceAway16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway16: ImageVector? = null
