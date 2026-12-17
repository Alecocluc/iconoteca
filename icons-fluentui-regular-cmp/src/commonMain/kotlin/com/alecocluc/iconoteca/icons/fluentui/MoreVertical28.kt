package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoreVertical28: ImageVector
    get() {
        if (_MoreVertical28 != null) {
            return _MoreVertical28!!
        }
        _MoreVertical28 = ImageVector.Builder(
            name = "MoreVertical28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                close()
                moveTo(11.75f, 22f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                close()
            }
        }.build()
        return _MoreVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _MoreVertical28: ImageVector? = null
