package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceBlocked16: ImageVector
    get() {
        if (_PresenceBlocked16 != null) {
            return _PresenceBlocked16!!
        }
        _PresenceBlocked16 = ImageVector.Builder(
            name = "PresenceBlocked16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                arcTo(8f, 8f, 0f, true, true, 0f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-2f, 0f)
                curveToRelative(0f, -1.3f, -0.41f, -2.5f, -1.1f, -3.48f)
                lineTo(4.51f, 12.9f)
                arcTo(6f, 6f, 0f, false, false, 14f, 8f)
                close()
                moveToRelative(-2.52f, -4.9f)
                arcToRelative(6f, 6f, 0f, false, false, -8.37f, 8.37f)
                lineToRelative(8.37f, -8.36f)
                close()
            }
        }.build()
        return _PresenceBlocked16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBlocked16: ImageVector? = null
