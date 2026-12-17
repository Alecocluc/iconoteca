package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rustdesk: ImageVector
    get() {
        if (_Rustdesk != null) {
            return _Rustdesk!!
        }
        _Rustdesk = ImageVector.Builder(
            name = "Rustdesk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.6081f, 5.6014f)
                lineToRelative(-1.9708f, 1.9588f)
                curveToRelative(-0.347f, 0.3111f, -0.515f, 0.8114f, -0.3203f, 1.2342f)
                curveToRelative(1.3127f, 2.7471f, 0.8142f, 6.0223f, -1.3403f, 8.175f)
                curveToRelative(-2.1554f, 2.1516f, -5.4343f, 2.6492f, -8.1842f, 1.3375f)
                curveToRelative(-0.4052f, -0.1819f, -0.8806f, -0.0277f, -1.1926f, 0.288f)
                lineToRelative(-2.0031f, 2.0003f)
                arcToRelative(1.0652f, 1.0652f, 0f, false, false, 0.192f, 1.6708f)
                arcToRelative(12.0048f, 12.0048f, 0f, false, false, 14.6864f, -1.765f)
                arcTo(11.9725f, 11.9725f, 0f, false, false, 22.2808f, 5.836f)
                arcToRelative(1.0652f, 1.0652f, 0f, false, false, -1.6727f, -0.2345f)
                close()
                moveTo(3.5614f, 3.4737f)
                arcTo(11.9716f, 11.9716f, 0f, false, false, 1.6967f, 18.137f)
                arcToRelative(1.0652f, 1.0652f, 0f, false, false, 1.6727f, 0.2345f)
                lineTo(5.33f, 16.4238f)
                curveToRelative(0.3554f, -0.3102f, 0.528f, -0.816f, 0.3314f, -1.2444f)
                curveToRelative(-1.3136f, -2.747f, -0.816f, -6.0222f, 1.3394f, -8.1749f)
                curveTo(9.1553f, 4.852f, 12.4351f, 4.3543f, 15.185f, 5.666f)
                curveToRelative(0.4006f, 0.1791f, 0.8695f, 0.0305f, 1.1824f, -0.2769f)
                lineToRelative(2.0142f, -2.0123f)
                arcToRelative(1.0634f, 1.0634f, 0f, false, false, -0.192f, -1.6708f)
                arcTo(12.0085f, 12.0085f, 0f, false, false, 3.519f, 3.5272f)
                close()
            }
        }.build()
        return _Rustdesk!!
    }

@Suppress("ObjectPropertyName")
private var _Rustdesk: ImageVector? = null
