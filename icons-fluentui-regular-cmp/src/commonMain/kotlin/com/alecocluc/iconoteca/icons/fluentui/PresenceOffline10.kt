package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOffline10: ImageVector
    get() {
        if (_PresenceOffline10 != null) {
            return _PresenceOffline10!!
        }
        _PresenceOffline10 = ImageVector.Builder(
            name = "PresenceOffline10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.85f, 3.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(5.71f, 5f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(5f, 5.71f)
                lineTo(3.85f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(4.29f, 5f)
                lineTo(3.15f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(5f, 4.29f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(0f, 5f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _PresenceOffline10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOffline10: ImageVector? = null
