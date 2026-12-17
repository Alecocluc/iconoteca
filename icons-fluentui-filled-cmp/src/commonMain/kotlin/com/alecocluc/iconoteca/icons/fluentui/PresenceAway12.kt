package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAway12: ImageVector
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
                moveTo(6f, 12f)
                arcTo(6f, 6f, 0f, true, false, 6f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0.5f, -8.75f)
                verticalLineToRelative(2.4f)
                lineToRelative(1.49f, 1.28f)
                arcTo(0.75f, 0.75f, 0f, true, true, 7f, 8.07f)
                lineToRelative(-1.75f, -1.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 6f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _PresenceAway12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway12: ImageVector? = null
