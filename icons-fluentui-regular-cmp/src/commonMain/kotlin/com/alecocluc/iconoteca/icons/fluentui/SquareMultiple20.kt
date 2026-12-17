package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareMultiple20: ImageVector
    get() {
        if (_SquareMultiple20 != null) {
            return _SquareMultiple20!!
        }
        _SquareMultiple20 = ImageVector.Builder(
            name = "SquareMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.09f, 4f)
                horizontalLineTo(5.05f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 2f)
                horizontalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineToRelative(-1.04f)
                curveToRelative(0.58f, -0.2f, 1f, -0.76f, 1f, -1.41f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                close()
                moveTo(4.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(3f, 7.5f)
                curveTo(3f, 6.67f, 3.67f, 6f, 4.5f, 6f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _SquareMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareMultiple20: ImageVector? = null
