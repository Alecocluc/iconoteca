package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SplitVertical32: ImageVector
    get() {
        if (_SplitVertical32 != null) {
            return _SplitVertical32!!
        }
        _SplitVertical32 = ImageVector.Builder(
            name = "SplitVertical32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 29f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(26f)
                close()
                moveToRelative(11.5f, -5f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 26.5f, 6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(-13f, -18f)
                horizontalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 26f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 22.5f)
                verticalLineToRelative(-13f)
                curveTo(4f, 8.67f, 4.67f, 8f, 5.5f, 8f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _SplitVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical32: ImageVector? = null
