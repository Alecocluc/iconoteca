package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceAvailable24: ImageVector
    get() {
        if (_PresenceAvailable24 != null) {
            return _PresenceAvailable24!!
        }
        _PresenceAvailable24 = ImageVector.Builder(
            name = "PresenceAvailable24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, 18f, 0f)
                arcToRelative(9f, 9f, 0f, false, true, -18f, 0f)
                close()
                moveToRelative(14.06f, -3.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(4.44f, -4.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
            }
        }.build()
        return _PresenceAvailable24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceAvailable24: ImageVector? = null
