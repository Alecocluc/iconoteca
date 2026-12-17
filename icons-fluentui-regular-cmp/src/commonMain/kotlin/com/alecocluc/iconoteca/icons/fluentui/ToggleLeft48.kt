package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleLeft48: ImageVector
    get() {
        if (_ToggleLeft48 != null) {
            return _ToggleLeft48!!
        }
        _ToggleLeft48 = ImageVector.Builder(
            name = "ToggleLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 24f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveTo(4f, 24f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 20f)
                horizontalLineTo(14f)
                arcTo(10f, 10f, 0f, false, true, 4f, 24f)
                close()
                moveToRelative(10f, -7.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                horizontalLineToRelative(20f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _ToggleLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleLeft48: ImageVector? = null
