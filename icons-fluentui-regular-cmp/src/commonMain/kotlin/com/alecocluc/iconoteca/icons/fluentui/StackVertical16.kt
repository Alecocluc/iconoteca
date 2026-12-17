package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackVertical16: ImageVector
    get() {
        if (_StackVertical16 != null) {
            return _StackVertical16!!
        }
        _StackVertical16 = ImageVector.Builder(
            name = "StackVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-7f, 4.5f)
                curveTo(3.67f, 6.5f, 3f, 7.17f, 3f, 8f)
                verticalLineToRelative(1.5f)
                curveToRelative(0.42f, -0.31f, 0.94f, -0.5f, 1.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.56f, 0f, 1.08f, 0.19f, 1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, -3.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(6f)
                curveToRelative(0.42f, -0.31f, 0.94f, -0.5f, 1.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.56f, 0f, 1.08f, 0.19f, 1.5f, 0.5f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _StackVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical16: ImageVector? = null
