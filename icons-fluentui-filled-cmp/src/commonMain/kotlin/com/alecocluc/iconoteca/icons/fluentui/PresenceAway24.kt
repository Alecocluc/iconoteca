package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAway24: ImageVector
    get() {
        if (_PresenceAway24 != null) {
            return _PresenceAway24!!
        }
        _PresenceAway24 = ImageVector.Builder(
            name = "PresenceAway24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(1f, -17.5f)
                verticalLineToRelative(4.81f)
                lineToRelative(2.98f, 2.55f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.96f, 2.28f)
                lineToRelative(-3.5f, -3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 12f)
                verticalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _PresenceAway24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway24: ImageVector? = null
