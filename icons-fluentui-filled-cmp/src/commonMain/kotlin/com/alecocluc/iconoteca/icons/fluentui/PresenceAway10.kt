package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAway10: ImageVector
    get() {
        if (_PresenceAway10 != null) {
            return _PresenceAway10!!
        }
        _PresenceAway10 = ImageVector.Builder(
            name = "PresenceAway10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 10f)
                arcTo(5f, 5f, 0f, true, false, 5f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveToRelative(0f, -7f)
                verticalLineToRelative(1.8f)
                lineToRelative(1.35f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 5f)
                verticalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _PresenceAway10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway10: ImageVector? = null
