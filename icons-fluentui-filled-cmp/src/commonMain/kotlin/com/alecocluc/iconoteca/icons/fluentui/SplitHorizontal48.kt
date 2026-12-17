package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitHorizontal48: ImageVector
    get() {
        if (_SplitHorizontal48 != null) {
            return _SplitHorizontal48!!
        }
        _SplitHorizontal48 = ImageVector.Builder(
            name = "SplitHorizontal48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42.75f, 25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                close()
                moveTo(8f, 39.75f)
                verticalLineTo(27.5f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(12.25f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                close()
                moveTo(40f, 21f)
                verticalLineTo(8.25f)
                curveTo(40f, 5.9f, 38.1f, 4f, 35.75f, 4f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(32f)
                close()
            }
        }.build()
        return _SplitHorizontal48!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal48: ImageVector? = null
