package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAway10: ImageVector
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
                moveTo(5f, 4.8f)
                verticalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.13f, 0.05f, 0.26f, 0.15f, 0.35f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(5f, 4.79f)
                close()
                moveToRelative(5f, 0.2f)
                arcTo(5f, 5f, 0f, true, true, 0f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveTo(9f, 5f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
            }
        }.build()
        return _PresenceAway10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAway10: ImageVector? = null
