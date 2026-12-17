package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Minimax: ImageVector
    get() {
        if (_Minimax != null) {
            return _Minimax!!
        }
        _Minimax = ImageVector.Builder(
            name = "Minimax",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.43f, 3.92f)
                arcToRelative(0.86f, 0.86f, 0f, true, false, -1.718f, 0f)
                verticalLineToRelative(14.236f)
                arcToRelative(1.999f, 1.999f, 0f, false, true, -3.997f, 0f)
                verticalLineTo(9.022f)
                arcToRelative(0.86f, 0.86f, 0f, true, false, -1.718f, 0f)
                verticalLineToRelative(3.87f)
                arcToRelative(1.999f, 1.999f, 0f, false, true, -3.997f, 0f)
                verticalLineTo(11.49f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, 1.139f, 0f)
                verticalLineToRelative(1.404f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, 1.719f, 0f)
                verticalLineTo(9.022f)
                arcToRelative(1.999f, 1.999f, 0f, false, true, 3.997f, 0f)
                verticalLineToRelative(9.134f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, 1.719f, 0f)
                verticalLineTo(3.92f)
                arcToRelative(1.998f, 1.998f, 0f, true, true, 3.996f, 0f)
                verticalLineToRelative(11.788f)
                arcToRelative(0.57f, 0.57f, 0f, true, true, -1.139f, 0f)
                close()
                moveToRelative(10.572f, 3.105f)
                arcToRelative(2f, 2f, 0f, false, false, -1.999f, 1.997f)
                verticalLineToRelative(7.63f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, -1.718f, 0f)
                verticalLineTo(3.923f)
                arcToRelative(1.999f, 1.999f, 0f, false, false, -3.997f, 0f)
                verticalLineToRelative(16.16f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, -1.719f, 0f)
                verticalLineTo(18.08f)
                arcToRelative(0.57f, 0.57f, 0f, true, false, -1.138f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1.998f, 1.998f, 0f, false, false, 3.996f, 0f)
                verticalLineTo(3.92f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, 1.719f, 0f)
                verticalLineToRelative(12.73f)
                arcToRelative(1.999f, 1.999f, 0f, false, false, 3.996f, 0f)
                verticalLineTo(9.023f)
                arcToRelative(0.86f, 0.86f, 0f, true, true, 1.72f, 0f)
                verticalLineToRelative(6.686f)
                arcToRelative(0.57f, 0.57f, 0f, false, false, 1.138f, 0f)
                verticalLineTo(9.022f)
                arcToRelative(2f, 2f, 0f, false, false, -1.998f, -1.997f)
            }
        }.build()
        return _Minimax!!
    }

@Suppress("ObjectPropertyName")
private var _Minimax: ImageVector? = null
