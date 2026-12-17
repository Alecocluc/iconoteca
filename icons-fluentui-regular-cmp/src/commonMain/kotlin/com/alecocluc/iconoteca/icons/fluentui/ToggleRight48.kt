package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleRight48: ImageVector
    get() {
        if (_ToggleRight48 != null) {
            return _ToggleRight48!!
        }
        _ToggleRight48 = ImageVector.Builder(
            name = "ToggleRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.5f, 24f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(14f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                horizontalLineToRelative(20f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                close()
                moveToRelative(-10f, -7.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                horizontalLineTo(14f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                horizontalLineToRelative(20f)
                close()
            }
        }.build()
        return _ToggleRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight48: ImageVector? = null
