package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tinyletter: ImageVector
    get() {
        if (_Tinyletter != null) {
            return _Tinyletter!!
        }
        _Tinyletter = ImageVector.Builder(
            name = "Tinyletter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.069f, 18.202f)
                horizontalLineToRelative(-4.913f)
                verticalLineToRelative(3.207f)
                lineToRelative(-4.22f, -3.207f)
                horizontalLineTo(4.93f)
                arcToRelative(0.643f, 0.643f, 0f, false, true, -0.643f, -0.642f)
                verticalLineToRelative(-1.69f)
                lineToRelative(3.987f, -3.028f)
                lineTo(12f, 15.672f)
                lineToRelative(3.725f, -2.83f)
                lineToRelative(3.987f, 3.03f)
                verticalLineToRelative(1.688f)
                arcToRelative(0.643f, 0.643f, 0f, false, true, -0.643f, 0.642f)
                close()
                moveTo(7.213f, 12.035f)
                lineToRelative(-2.925f, 2.222f)
                verticalLineTo(9.813f)
                close()
                moveToRelative(12.499f, -2.222f)
                verticalLineToRelative(4.444f)
                lineToRelative(-2.925f, -2.222f)
                close()
                moveTo(4.932f, 5.61f)
                horizontalLineToRelative(2.735f)
                lineTo(12f, 9.128f)
                lineToRelative(4.338f, -3.518f)
                horizontalLineToRelative(2.73f)
                curveToRelative(0.355f, 0f, 0.644f, 0.288f, 0.644f, 0.642f)
                verticalLineToRelative(1.946f)
                lineTo(12f, 14.058f)
                lineToRelative(-7.712f, -5.86f)
                verticalLineTo(6.252f)
                curveToRelative(0f, -0.354f, 0.289f, -0.642f, 0.643f, -0.642f)
                close()
                moveToRelative(3.407f, -3.772f)
                curveToRelative(0.356f, -0.356f, 0.83f, -0.553f, 1.335f, -0.553f)
                curveToRelative(0.504f, 0f, 0.978f, 0.197f, 1.334f, 0.553f)
                lineTo(12f, 2.83f)
                lineToRelative(0.992f, -0.992f)
                curveToRelative(0.356f, -0.356f, 0.83f, -0.553f, 1.334f, -0.553f)
                curveToRelative(0.505f, 0f, 0.979f, 0.197f, 1.335f, 0.553f)
                curveToRelative(0.357f, 0.357f, 0.553f, 0.83f, 0.553f, 1.335f)
                curveToRelative(0f, 0.494f, -0.188f, 0.959f, -0.53f, 1.313f)
                lineTo(12f, 7.473f)
                lineTo(8.317f, 4.486f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, 0.022f, -2.648f)
                close()
                moveToRelative(10.73f, 2.486f)
                horizontalLineToRelative(-1.787f)
                arcTo(3.167f, 3.167f, 0f, false, false, 16.57f, 0.93f)
                curveTo(15.97f, 0.33f, 15.174f, 0f, 14.326f, 0f)
                curveToRelative(-0.847f, 0f, -1.644f, 0.33f, -2.243f, 0.93f)
                lineTo(12f, 1.011f)
                lineTo(11.917f, 0.93f)
                curveTo(11.317f, 0.33f, 10.521f, 0f, 9.674f, 0f)
                curveTo(8.826f, 0f, 8.029f, 0.33f, 7.43f, 0.93f)
                arcToRelative(3.176f, 3.176f, 0f, false, false, -0.711f, 3.394f)
                horizontalLineTo(4.93f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, -1.928f, 1.928f)
                verticalLineTo(17.56f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, 1.928f, 1.928f)
                horizontalLineToRelative(4.572f)
                lineTo(15.44f, 24f)
                verticalLineToRelative(-4.512f)
                horizontalLineToRelative(3.628f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, 1.928f, -1.928f)
                verticalLineTo(6.252f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, -1.928f, -1.928f)
            }
        }.build()
        return _Tinyletter!!
    }

@Suppress("ObjectPropertyName")
private var _Tinyletter: ImageVector? = null
