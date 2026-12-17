package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gcore: ImageVector
    get() {
        if (_Gcore != null) {
            return _Gcore!!
        }
        _Gcore = ImageVector.Builder(
            name = "Gcore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.2852f, 12f)
                curveToRelative(0f, 6.627f, -5.3608f, 12f, -11.973f, 12f)
                curveToRelative(-2.6711f, 0f, -5.1385f, -0.877f, -7.1298f, -2.3583f)
                curveToRelative(1.1668f, 0.6558f, 3.0299f, 1.4182f, 5.392f, 1.4187f)
                curveToRelative(2.7791f, 0f, 5.4545f, -1.0542f, 7.4915f, -2.9458f)
                arcToRelative(11.06f, 11.06f, 0f, false, false, 3.5004f, -7.2625f)
                arcToRelative(8.3f, 8.3f, 0f, false, false, 0.05f, -0.7875f)
                curveToRelative(0.0099f, -0.4174f, -0.0662f, -1.0793f, -0.075f, -1.2959f)
                lineToRelative(-0.0103f, 0.0104f)
                arcToRelative(24f, 24f, 0f, false, false, -0.1018f, -0.8145f)
                horizontalLineToRelative(-8.6868f)
                curveToRelative(-0.7485f, 1.398f, -1.486f, 2.8019f, -2.2262f, 4.2042f)
                horizontalLineToRelative(6.5644f)
                arcToRelative(6.91f, 6.91f, 0f, false, true, -1.0747f, 2.0187f)
                arcToRelative(6.82f, 6.82f, 0f, false, true, -2.403f, 1.9813f)
                arcToRelative(6.796f, 6.796f, 0f, false, true, -3.0306f, 0.7082f)
                curveToRelative(-0.8044f, 0f, -1.6026f, -0.1458f, -2.3572f, -0.425f)
                arcToRelative(6.845f, 6.845f, 0f, false, true, -3.2635f, -2.5145f)
                arcTo(6.893f, 6.893f, 0f, false, true, 1.7148f, 12f)
                arcToRelative(6.88f, 6.88f, 0f, false, true, 0.5218f, -2.6312f)
                arcToRelative(6.92f, 6.92f, 0f, false, true, 1.4862f, -2.2313f)
                arcToRelative(6.82f, 6.82f, 0f, false, true, 2.2263f, -1.4896f)
                curveToRelative(0.8335f, -0.3437f, 1.7252f, -0.5229f, 2.6253f, -0.5229f)
                arcToRelative(6.82f, 6.82f, 0f, false, true, 4.043f, 1.3208f)
                curveToRelative(0.6626f, -1.2376f, 1.317f, -2.4795f, 1.9726f, -3.7208f)
                curveTo(11.1651f, 0.4884f, 6.7805f, 0.3489f, 3.2156f, 2.3292f)
                curveTo(5.205f, 0.8667f, 7.6577f, 0f, 10.3122f, 0f)
                curveToRelative(6.6122f, 0f, 11.973f, 5.373f, 11.973f, 12f)
            }
        }.build()
        return _Gcore!!
    }

@Suppress("ObjectPropertyName")
private var _Gcore: ImageVector? = null
