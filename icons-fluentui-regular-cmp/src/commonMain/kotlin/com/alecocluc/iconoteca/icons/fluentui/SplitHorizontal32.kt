package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SplitHorizontal32: ImageVector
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
                moveToRelative(5f, 11.5f)
                verticalLineToRelative(-8f)
                horizontalLineTo(6f)
                verticalLineToRelative(8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-13f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 26.5f)
                close()
                moveToRelative(18f, -13f)
                verticalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 22.5f, 2f)
                horizontalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 5.5f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8f)
                curveTo(8f, 4.67f, 8.67f, 4f, 9.5f, 4f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _SplitHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal32: ImageVector? = null
