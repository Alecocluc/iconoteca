package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareMultiple16: ImageVector
    get() {
        if (_SquareMultiple16 != null) {
            return _SquareMultiple16!!
        }
        _SquareMultiple16 = ImageVector.Builder(
            name = "SquareMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.08f, 4f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.91f)
                curveToRelative(0.58f, -0.2f, 1f, -0.76f, 1f, -1.41f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6.5f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.42f, 1f)
                close()
                moveTo(4.5f, 5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _SquareMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _SquareMultiple16: ImageVector? = null
