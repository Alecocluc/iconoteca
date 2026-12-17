package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Atari: ImageVector
    get() {
        if (_Atari != null) {
            return _Atari!!
        }
        _Atari = ImageVector.Builder(
            name = "Atari",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 21.653f)
                reflectiveCurveToRelative(3.154f, -0.355f, 5.612f, -2.384f)
                curveToRelative(2.339f, -1.93f, 3.185f, -3.592f, 3.77f, -5.476f)
                curveToRelative(0.584f, -1.885f, 0.671f, -6.419f, 0.671f, -7.764f)
                verticalLineTo(2.346f)
                horizontalLineTo(8.598f)
                verticalLineToRelative(1.365f)
                curveToRelative(-0.024f, 2.041f, -0.2f, 5.918f, -1.135f, 8.444f)
                curveTo(5.203f, 18.242f, 0f, 18.775f, 0f, 18.775f)
                close()
                moveToRelative(24f, 0f)
                reflectiveCurveToRelative(-3.154f, -0.355f, -5.61f, -2.384f)
                curveToRelative(-2.342f, -1.93f, -3.187f, -3.592f, -3.772f, -5.476f)
                curveToRelative(-0.583f, -1.885f, -0.671f, -6.419f, -0.671f, -7.764f)
                verticalLineTo(2.346f)
                horizontalLineTo(15.4f)
                lineToRelative(0.001f, 1.365f)
                curveToRelative(0.024f, 2.041f, 0.202f, 5.918f, 1.138f, 8.444f)
                curveToRelative(2.258f, 6.087f, 7.46f, 6.62f, 7.46f, 6.62f)
                close()
                moveTo(10.659f, 2.348f)
                horizontalLineToRelative(2.685f)
                verticalLineToRelative(19.306f)
                horizontalLineTo(10.66f)
                close()
            }
        }.build()
        return _Atari!!
    }

@Suppress("ObjectPropertyName")
private var _Atari: ImageVector? = null
