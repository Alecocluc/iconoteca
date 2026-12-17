package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoreVertical24: ImageVector
    get() {
        if (_MoreVertical24 != null) {
            return _MoreVertical24!!
        }
        _MoreVertical24 = ImageVector.Builder(
            name = "MoreVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, 3.5f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, 3.5f)
                close()
                moveTo(10.25f, 18f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.5f, 0f)
                close()
            }
        }.build()
        return _MoreVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _MoreVertical24: ImageVector? = null
