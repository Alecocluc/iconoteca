package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MoreVertical20: ImageVector
    get() {
        if (_MoreVertical20 != null) {
            return _MoreVertical20!!
        }
        _MoreVertical20 = ImageVector.Builder(
            name = "MoreVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                arcTo(1.75f, 1.75f, 0f, true, true, 10f, 3f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, 3.5f)
                close()
                moveTo(10f, 17f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, 3.5f)
                close()
                moveToRelative(-1.75f, -7f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.5f, 0f)
                close()
            }
        }.build()
        return _MoreVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _MoreVertical20: ImageVector? = null
