package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackVertical32: ImageVector
    get() {
        if (_StackVertical32 != null) {
            return _StackVertical32!!
        }
        _StackVertical32 = ImageVector.Builder(
            name = "StackVertical32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 21.5f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 14.5f)
                verticalLineToRelative(3.26f)
                arcTo(4.48f, 4.48f, 0f, false, true, 7.5f, 17f)
                horizontalLineToRelative(17f)
                curveToRelative(0.93f, 0f, 1.78f, 0.28f, 2.5f, 0.76f)
                verticalLineTo(14.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(0f, -7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(3.26f)
                arcTo(4.48f, 4.48f, 0f, false, true, 7.5f, 10f)
                horizontalLineToRelative(17f)
                curveToRelative(0.93f, 0f, 1.78f, 0.28f, 2.5f, 0.76f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _StackVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical32: ImageVector? = null
