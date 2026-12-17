package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitVertical48: ImageVector
    get() {
        if (_SplitVertical48 != null) {
            return _SplitVertical48!!
        }
        _SplitVertical48 = ImageVector.Builder(
            name = "SplitVertical48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(5.25f)
                close()
                moveTo(39.75f, 40f)
                horizontalLineTo(27.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(12.25f)
                curveTo(42.1f, 8f, 44f, 9.9f, 44f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(44f, 38.1f, 42.1f, 40f, 39.75f, 40f)
                close()
                moveTo(21f, 8f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 38.1f, 5.9f, 40f, 8.25f, 40f)
                horizontalLineTo(21f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _SplitVertical48!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical48: ImageVector? = null
