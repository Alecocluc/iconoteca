package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAway16: ImageVector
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
                moveTo(8.5f, 7.52f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.3f, 0.14f, 0.6f, 0.38f, 0.78f)
                lineToRelative(2.5f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 1.24f, -1.56f)
                lineTo(8.5f, 7.52f)
                close()
                moveTo(8f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcTo(8f, 8f, 0f, false, false, 8f, 0f)
                close()
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
            }
        }.build()
        return _PresenceAway16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway16: ImageVector? = null
