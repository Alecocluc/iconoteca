package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceBlocked12: ImageVector
    get() {
        if (_PresenceBlocked12 != null) {
            return _PresenceBlocked12!!
        }
        _PresenceBlocked12 = ImageVector.Builder(
            name = "PresenceBlocked12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                arcTo(6f, 6f, 0f, true, true, 0f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                curveToRelative(0f, -0.97f, -0.3f, -1.87f, -0.83f, -2.6f)
                lineTo(3.39f, 9.66f)
                arcTo(4.5f, 4.5f, 0f, false, false, 10.5f, 6f)
                close()
                moveTo(8.6f, 2.33f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.28f, 6.28f)
                lineToRelative(6.29f, -6.28f)
                close()
            }
        }.build()
        return _PresenceBlocked12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBlocked12: ImageVector? = null
