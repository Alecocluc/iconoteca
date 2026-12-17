package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Celestron: ImageVector
    get() {
        if (_Celestron != null) {
            return _Celestron!!
        }
        _Celestron = ImageVector.Builder(
            name = "Celestron",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0.002f)
                curveToRelative(-6.6266f, 0f, -12f, 5.3712f, -12f, 12f)
                curveToRelative(0f, 6.6275f, 5.3734f, 11.996f, 12f, 11.996f)
                curveToRelative(1.7452f, 0f, 3.4033f, -0.3698f, 4.8984f, -1.041f)
                curveTo(10.7585f, 21.2392f, 2.2788f, 17.3246f, 3.25f, 9.5312f)
                curveToRelative(0.6406f, -5.1338f, 7.2145f, -8.46f, 13.8047f, -8.414f)
                curveTo(15.518f, 0.4012f, 13.8062f, 0.002f, 12f, 0.002f)
                close()
                moveToRelative(5.4297f, 1.8437f)
                curveToRelative(-5.0918f, -0.049f, -9.3055f, 2.0411f, -9.6875f, 5.5566f)
                curveToRelative(-0.6046f, 5.5956f, 7.1547f, 8.8084f, 11.8437f, 10.1407f)
                curveToRelative(0.9056f, 0.2592f, 1.8969f, 0.4197f, 2.7676f, 0.5234f)
                curveTo(23.399f, 16.286f, 24f, 14.2111f, 24f, 12.002f)
                curveToRelative(0f, -4.2502f, -2.21f, -7.9827f, -5.541f, -10.1172f)
                arcToRelative(18.6755f, 18.6755f, 0f, false, false, -1.0293f, -0.0391f)
                close()
            }
        }.build()
        return _Celestron!!
    }

@Suppress("ObjectPropertyName")
private var _Celestron: ImageVector? = null
