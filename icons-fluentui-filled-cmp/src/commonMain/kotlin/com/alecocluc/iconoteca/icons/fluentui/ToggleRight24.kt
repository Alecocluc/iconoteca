package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ToggleRight24: ImageVector
    get() {
        if (_ToggleRight24 != null) {
            return _ToggleRight24!!
        }
        _ToggleRight24 = ImageVector.Builder(
            name = "ToggleRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                horizontalLineTo(7f)
                close()
                moveToRelative(9.75f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _ToggleRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight24: ImageVector? = null
