package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackVertical20: ImageVector
    get() {
        if (_StackVertical20 != null) {
            return _StackVertical20!!
        }
        _StackVertical20 = ImageVector.Builder(
            name = "StackVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(1f, 6f)
                curveToRelative(0.42f, -0.31f, 0.94f, -0.5f, 1.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.56f, 0f, 1.08f, 0.19f, 1.5f, 0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 8f, 4f, 8.67f, 4f, 9.5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(12f, -6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(2f)
                curveToRelative(0.42f, -0.31f, 0.94f, -0.5f, 1.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.56f, 0f, 1.08f, 0.19f, 1.5f, 0.5f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _StackVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical20: ImageVector? = null
