package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ToggleRight28: ImageVector
    get() {
        if (_ToggleRight28 != null) {
            return _ToggleRight28!!
        }
        _ToggleRight28 = ImageVector.Builder(
            name = "ToggleRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 14f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(12f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                close()
                moveToRelative(-7f, 3f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _ToggleRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight28: ImageVector? = null
