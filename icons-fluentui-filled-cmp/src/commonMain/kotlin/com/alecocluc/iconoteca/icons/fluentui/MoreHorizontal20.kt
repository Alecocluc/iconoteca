package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MoreHorizontal20: ImageVector
    get() {
        if (_MoreHorizontal20 != null) {
            return _MoreHorizontal20!!
        }
        _MoreHorizontal20 = ImageVector.Builder(
            name = "MoreHorizontal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 10f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveTo(15f, 11.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
            }
        }.build()
        return _MoreHorizontal20!!
    }

@Suppress("ObjectPropertyName")
private var _MoreHorizontal20: ImageVector? = null
