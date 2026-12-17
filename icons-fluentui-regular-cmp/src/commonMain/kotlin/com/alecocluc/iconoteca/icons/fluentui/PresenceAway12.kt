package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAway12: ImageVector
    get() {
        if (_PresenceAway12 != null) {
            return _PresenceAway12!!
        }
        _PresenceAway12 = ImageVector.Builder(
            name = "PresenceAway12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5.66f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(6f)
                curveToRelative(0f, 0.22f, 0.1f, 0.43f, 0.26f, 0.57f)
                lineToRelative(1.75f, 1.5f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8f, 6.93f)
                lineTo(6.5f, 5.66f)
                close()
                moveTo(12f, 6f)
                arcTo(6f, 6f, 0f, true, true, 0f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
            }
        }.build()
        return _PresenceAway12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway12: ImageVector? = null
