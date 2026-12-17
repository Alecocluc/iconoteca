package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tv4play: ImageVector
    get() {
        if (_Tv4play != null) {
            return _Tv4play!!
        }
        _Tv4play = ImageVector.Builder(
            name = "Tv4play",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.374f, 15.93f)
                verticalLineTo(3.718f)
                curveToRelative(0f, -0.209f, -0.279f, -0.307f, -0.402f, -0.12f)
                lineTo(0.037f, 18.289f)
                arcToRelative(0.199f, 0.199f, 0f, false, false, -0.006f, 0.223f)
                curveToRelative(0.036f, 0.072f, 0.108f, 0.12f, 0.192f, 0.12f)
                horizontalLineToRelative(7.331f)
                verticalLineToRelative(1.656f)
                curveToRelative(0f, 0.113f, 0.102f, 0.215f, 0.222f, 0.215f)
                horizontalLineToRelative(2.376f)
                curveToRelative(0.12f, 0f, 0.222f, -0.102f, 0.222f, -0.215f)
                verticalLineToRelative(-1.656f)
                horizontalLineToRelative(1.435f)
                curveToRelative(0.12f, 0f, 0.222f, -0.096f, 0.222f, -0.222f)
                verticalLineToRelative(-2.257f)
                arcToRelative(0.22f, 0.22f, 0f, false, false, -0.224f, -0.222f)
                close()
                moveToRelative(-2.826f, 0.008f)
                horizontalLineTo(4.795f)
                lineToRelative(2.753f, -4.073f)
                close()
                moveToRelative(16.313f, -3.744f)
                lineTo(16.704f, 8.06f)
                curveToRelative(-0.078f, -0.049f, -0.169f, 0.035f, -0.132f, 0.12f)
                arcToRelative(10.53f, 10.53f, 0f, false, true, 0.894f, 4.26f)
                curveToRelative(0f, 1.512f, -0.317f, 2.952f, -0.888f, 4.248f)
                curveToRelative(-0.036f, 0.083f, 0.053f, 0.161f, 0.131f, 0.12f)
                lineToRelative(7.152f, -4.127f)
                arcToRelative(0.283f, 0.283f, 0f, false, false, 0f, -0.487f)
                close()
            }
        }.build()
        return _Tv4play!!
    }

@Suppress("ObjectPropertyName")
private var _Tv4play: ImageVector? = null
