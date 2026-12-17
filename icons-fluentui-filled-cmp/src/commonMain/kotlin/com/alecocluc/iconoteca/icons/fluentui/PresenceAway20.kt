package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAway20: ImageVector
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
                moveTo(10f, 20f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(0f, -14f)
                verticalLineTo(9.6f)
                lineToRelative(2.7f, 2.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineToRelative(-3f, -3f)
                arcTo(1f, 1f, 0f, false, true, 8f, 10f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
            }
        }.build()
        return _PresenceAway20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway20: ImageVector? = null
