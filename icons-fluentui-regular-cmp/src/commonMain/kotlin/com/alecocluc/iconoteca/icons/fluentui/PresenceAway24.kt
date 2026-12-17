package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAway24: ImageVector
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
                moveTo(13f, 11.31f)
                verticalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.44f, 0.2f, 0.85f, 0.52f, 1.14f)
                lineToRelative(3.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.96f, -2.28f)
                lineTo(13f, 11.31f)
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
        return _PresenceAway24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway24: ImageVector? = null
