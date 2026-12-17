package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceBlocked10: ImageVector
    get() {
        if (_PresenceBlocked10 != null) {
            return _PresenceBlocked10!!
        }
        _PresenceBlocked10 = ImageVector.Builder(
            name = "PresenceBlocked10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                arcTo(5f, 5f, 0f, true, false, 0f, 5f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(9f, 5f)
                arcToRelative(4f, 4f, 0f, false, true, -6.45f, 3.16f)
                lineToRelative(5.61f, -5.61f)
                curveTo(8.69f, 3.22f, 9f, 4.08f, 9f, 5f)
                close()
                moveTo(7.45f, 1.84f)
                lineTo(1.84f, 7.45f)
                arcToRelative(4f, 4f, 0f, false, true, 5.61f, -5.61f)
                close()
            }
        }.build()
        return _PresenceBlocked10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBlocked10: ImageVector? = null
