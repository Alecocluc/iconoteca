package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAway20: ImageVector
    get() {
        if (_PresenceAway20 != null) {
            return _PresenceAway20!!
        }
        _PresenceAway20 = ImageVector.Builder(
            name = "PresenceAway20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 9.59f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.27f, 0.1f, 0.52f, 0.3f, 0.7f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.4f)
                lineTo(10f, 9.58f)
                close()
                moveToRelative(-10f, 0.4f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _PresenceAway20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway20: ImageVector? = null
