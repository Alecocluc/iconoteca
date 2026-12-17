package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stack16: ImageVector
    get() {
        if (_Stack16 != null) {
            return _Stack16!!
        }
        _Stack16 = ImageVector.Builder(
            name = "Stack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                curveTo(1f, 2.67f, 1.67f, 2f, 2.5f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 8.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(2.58f, 10f)
                curveToRelative(0.21f, 0.58f, 0.77f, 1f, 1.42f, 1f)
                horizontalLineToRelative(3f)
                arcTo(5.5f, 5.5f, 0f, false, false, 15f, 8.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 13f)
                horizontalLineTo(5.08f)
                close()
                moveToRelative(-0.58f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 8.5f)
                verticalLineTo(4.09f)
                curveToRelative(0.58f, 0.2f, 1f, 0.76f, 1f, 1.41f)
                verticalLineToRelative(3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Stack16!!
    }

@Suppress("ObjectPropertyName")
private var _Stack16: ImageVector? = null
