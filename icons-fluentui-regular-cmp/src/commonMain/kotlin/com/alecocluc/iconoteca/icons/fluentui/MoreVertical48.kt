package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoreVertical48: ImageVector
    get() {
        if (_MoreVertical48 != null) {
            return _MoreVertical48!!
        }
        _MoreVertical48 = ImageVector.Builder(
            name = "MoreVertical48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 15.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                close()
                moveToRelative(0f, 11.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                close()
                moveToRelative(-3.25f, 8.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -6.5f, 0f)
                close()
            }
        }.build()
        return _MoreVertical48!!
    }

@Suppress("ObjectPropertyName")
private var _MoreVertical48: ImageVector? = null
