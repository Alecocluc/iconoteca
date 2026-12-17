package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Electronfiddle: ImageVector
    get() {
        if (_Electronfiddle != null) {
            return _Electronfiddle!!
        }
        _Electronfiddle = ImageVector.Builder(
            name = "Electronfiddle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 0f)
                curveToRelative(-0.6312f, 0f, -1.1429f, 0.5117f, -1.1429f, 1.1429f)
                verticalLineToRelative(13.8583f)
                curveToRelative(-1.9716f, 0.5075f, -3.4285f, 2.2973f, -3.4285f, 4.4274f)
                curveTo(3.4286f, 21.9533f, 5.4753f, 24f, 8f, 24f)
                curveToRelative(2.5247f, 0f, 4.5714f, -2.0467f, 4.5714f, -4.5714f)
                curveToRelative(0f, -2.1301f, -1.4569f, -3.92f, -3.4285f, -4.4274f)
                verticalLineToRelative(-4.7155f)
                horizontalLineToRelative(4.7346f)
                curveToRelative(0.541f, 0f, 0.9796f, -0.5117f, 0.9796f, -1.1428f)
                curveToRelative(0f, -0.6312f, -0.4386f, -1.1429f, -0.9796f, -1.1429f)
                horizontalLineTo(9.143f)
                verticalLineTo(2.2857f)
                horizontalLineToRelative(10.2857f)
                curveToRelative(0.6312f, 0f, 1.1428f, -0.5117f, 1.1428f, -1.1428f)
                curveTo(20.5714f, 0.5117f, 20.0598f, 0f, 19.4286f, 0f)
                close()
                moveToRelative(0f, 17.1429f)
                curveToRelative(1.2624f, 0f, 2.2857f, 1.0233f, 2.2857f, 2.2857f)
                curveToRelative(0f, 1.2623f, -1.0233f, 2.2857f, -2.2857f, 2.2857f)
                curveToRelative(-1.2624f, 0f, -2.2857f, -1.0234f, -2.2857f, -2.2857f)
                curveToRelative(0f, -1.2624f, 1.0233f, -2.2857f, 2.2857f, -2.2857f)
                close()
            }
        }.build()
        return _Electronfiddle!!
    }

@Suppress("ObjectPropertyName")
private var _Electronfiddle: ImageVector? = null
