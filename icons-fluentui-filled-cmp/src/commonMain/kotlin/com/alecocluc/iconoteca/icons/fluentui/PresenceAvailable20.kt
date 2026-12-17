package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceAvailable20: ImageVector
    get() {
        if (_PresenceAvailable20 != null) {
            return _PresenceAvailable20!!
        }
        _PresenceAvailable20 = ImageVector.Builder(
            name = "PresenceAvailable20",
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
                moveToRelative(4.2f, -11.8f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.4f)
                lineTo(9f, 10.58f)
                lineToRelative(3.8f, -3.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                close()
            }
        }.build()
        return _PresenceAvailable20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAvailable20: ImageVector? = null
