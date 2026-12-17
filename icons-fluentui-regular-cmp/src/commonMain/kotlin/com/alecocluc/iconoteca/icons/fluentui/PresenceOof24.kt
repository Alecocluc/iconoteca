package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOof24: ImageVector
    get() {
        if (_PresenceOof24 != null) {
            return _PresenceOof24!!
        }
        _PresenceOof24 = ImageVector.Builder(
            name = "PresenceOof24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.56f, 9.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-4f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(4f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineToRelative(-1.44f, -1.44f)
                horizontalLineToRelative(5.38f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                horizontalLineToRelative(-5.38f)
                lineToRelative(1.44f, -1.44f)
                close()
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, 18f, 0f)
                arcToRelative(9f, 9f, 0f, false, true, -18f, 0f)
                close()
            }
        }.build()
        return _PresenceOof24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOof24: ImageVector? = null
