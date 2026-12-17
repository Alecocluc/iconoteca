package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitHorizontal32: ImageVector
    get() {
        if (_SplitHorizontal32 != null) {
            return _SplitHorizontal32!!
        }
        _SplitHorizontal32 = ImageVector.Builder(
            name = "SplitHorizontal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, 11.5f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6f, 26.5f)
                close()
                moveToRelative(20f, -13f)
                verticalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 22.5f, 2f)
                horizontalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 5.5f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(20f)
                close()
            }
        }.build()
        return _SplitHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal32: ImageVector? = null
