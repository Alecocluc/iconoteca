package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceBlocked20: ImageVector
    get() {
        if (_PresenceBlocked20 != null) {
            return _PresenceBlocked20!!
        }
        _PresenceBlocked20 = ImageVector.Builder(
            name = "PresenceBlocked20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -12.9f, 6.32f)
                lineTo(16.31f, 5.09f)
                arcTo(7.97f, 7.97f, 0f, false, true, 18f, 10f)
                close()
                moveToRelative(-3.1f, -6.32f)
                lineTo(3.69f, 14.91f)
                arcTo(8f, 8f, 0f, false, true, 14.91f, 3.68f)
                close()
            }
        }.build()
        return _PresenceBlocked20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBlocked20: ImageVector? = null
