package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackStar16: ImageVector
    get() {
        if (_StackStar16 != null) {
            return _StackStar16!!
        }
        _StackStar16 = ImageVector.Builder(
            name = "StackStar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                curveTo(1.67f, 2f, 1f, 2.67f, 1f, 3.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(3.92f, 1.73f)
                lineToRelative(0.63f, 0.98f)
                lineToRelative(1.04f, 0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.25f, 0.86f)
                lineToRelative(-0.77f, 0.73f)
                lineToRelative(0.4f, 1.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, 0.56f)
                lineTo(6f, 7.65f)
                lineToRelative(-1.23f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, -0.56f)
                lineToRelative(0.41f, -1.36f)
                lineToRelative(-0.77f, -0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.25f, -0.86f)
                lineToRelative(1.04f, -0.2f)
                lineToRelative(0.63f, -0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0f)
                close()
                moveTo(3.09f, 11f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3.09f)
                close()
                moveToRelative(2f, 2f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineToRelative(4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 15f, 9.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(9.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(5.09f)
                close()
            }
        }.build()
        return _StackStar16!!
    }

@Suppress("ObjectPropertyName")
private var _StackStar16: ImageVector? = null
