package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackVertical32: ImageVector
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
                verticalLineToRelative(20.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(21.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-17f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 9.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.97f)
                curveToRelative(0.6f, -0.3f, 1.28f, -0.47f, 2f, -0.47f)
                horizontalLineToRelative(17f)
                curveToRelative(0.72f, 0f, 1.4f, 0.17f, 2f, 0.47f)
                verticalLineTo(14.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.97f)
                curveToRelative(0.6f, -0.3f, 1.28f, -0.47f, 2f, -0.47f)
                horizontalLineToRelative(17f)
                curveToRelative(0.72f, 0f, 1.4f, 0.17f, 2f, 0.47f)
                verticalLineTo(7.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _StackVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical32: ImageVector? = null
