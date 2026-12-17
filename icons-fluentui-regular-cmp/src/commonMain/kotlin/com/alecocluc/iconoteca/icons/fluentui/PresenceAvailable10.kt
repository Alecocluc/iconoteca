package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAvailable10: ImageVector
    get() {
        if (_PresenceAvailable10 != null) {
            return _PresenceAvailable10!!
        }
        _PresenceAvailable10 = ImageVector.Builder(
            name = "PresenceAvailable10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 5f, 0f)
                close()
                moveTo(1f, 5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(6.1f, -1.6f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(4.85f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(1.9f, -1.9f)
                curveToRelative(0.2f, -0.19f, 0.5f, -0.19f, 0.7f, 0f)
                close()
            }
        }.build()
        return _PresenceAvailable10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAvailable10: ImageVector? = null
