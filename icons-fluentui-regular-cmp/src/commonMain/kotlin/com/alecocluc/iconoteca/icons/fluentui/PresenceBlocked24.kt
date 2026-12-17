package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceBlocked24: ImageVector
    get() {
        if (_PresenceBlocked24 != null) {
            return _PresenceBlocked24!!
        }
        _PresenceBlocked24 = ImageVector.Builder(
            name = "PresenceBlocked24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-3f, 0f)
                curveToRelative(0f, -1.94f, -0.62f, -3.74f, -1.66f, -5.21f)
                lineTo(6.79f, 19.34f)
                arcTo(9f, 9f, 0f, false, false, 21f, 12f)
                close()
                moveToRelative(-3.79f, -7.34f)
                arcTo(9f, 9f, 0f, false, false, 4.66f, 17.21f)
                lineTo(17.21f, 4.66f)
                close()
            }
        }.build()
        return _PresenceBlocked24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBlocked24: ImageVector? = null
