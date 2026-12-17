package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAvailable12: ImageVector
    get() {
        if (_PresenceAvailable12 != null) {
            return _PresenceAvailable12!!
        }
        _PresenceAvailable12 = ImageVector.Builder(
            name = "PresenceAvailable12",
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
                moveToRelative(2.53f, -6.72f)
                lineTo(5.78f, 8.03f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.47f, 0.47f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _PresenceAvailable12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAvailable12: ImageVector? = null
