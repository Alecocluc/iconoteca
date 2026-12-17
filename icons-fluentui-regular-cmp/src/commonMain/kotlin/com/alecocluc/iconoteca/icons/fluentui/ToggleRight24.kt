package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleRight24: ImageVector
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
                moveTo(16.75f, 14.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(2f, 12f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                close()
                moveToRelative(5f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(10f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ToggleRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight24: ImageVector? = null
