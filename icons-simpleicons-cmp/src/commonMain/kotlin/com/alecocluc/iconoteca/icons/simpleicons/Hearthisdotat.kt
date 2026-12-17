package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hearthisdotat: ImageVector
    get() {
        if (_Hearthisdotat != null) {
            return _Hearthisdotat!!
        }
        _Hearthisdotat = ImageVector.Builder(
            name = "Hearthisdotat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.485f, 3.515f)
                curveTo(15.799f, -1.17f, 8.2f, -1.17f, 3.515f, 3.515f)
                curveToRelative(-4.687f, 4.686f, -4.687f, 12.285f, 0f, 16.97f)
                curveToRelative(4.685f, 4.686f, 12.284f, 4.686f, 16.97f, 0f)
                curveToRelative(4.687f, -4.685f, 4.687f, -12.284f, 0f, -16.97f)
                close()
                moveToRelative(-5.81f, 14.433f)
                curveToRelative(-0.252f, 0.252f, -1.25f, 0.562f, -1.25f, -0.012f)
                curveToRelative(0f, -0.573f, -0.157f, -3.089f, -2.028f, -4.958f)
                curveToRelative(-1.88f, -1.88f, -4.55f, -2.192f, -5.056f, -2.192f)
                curveToRelative(-0.506f, 0f, -0.331f, -1f, -0.078f, -1.252f)
                curveToRelative(0.253f, -0.253f, 0.558f, -0.15f, 1.064f, -0.15f)
                curveToRelative(0f, 0f, 3.445f, 0.464f, 5.326f, 2.345f)
                curveToRelative(1.868f, 1.869f, 2.173f, 5.153f, 2.173f, 5.153f)
                curveToRelative(0f, 0.463f, 0.102f, 0.813f, -0.15f, 1.066f)
                close()
                moveToRelative(4.022f, -0.509f)
                curveToRelative(-0.36f, 0.36f, -1.786f, 0.803f, -1.786f, -0.015f)
                curveToRelative(0f, -0.82f, -0.224f, -4.41f, -2.893f, -7.079f)
                curveTo(11.335f, 7.662f, 7.524f, 7.217f, 6.8f, 7.217f)
                curveToRelative(-0.723f, 0f, -0.473f, -1.426f, -0.113f, -1.787f)
                curveToRelative(0.361f, -0.36f, 0.799f, -0.214f, 1.52f, -0.214f)
                curveToRelative(0f, 0f, 4.918f, 0.663f, 7.603f, 3.348f)
                curveToRelative(2.666f, 2.667f, 3.1f, 7.356f, 3.1f, 7.356f)
                curveToRelative(0f, 0.658f, 0.147f, 1.158f, -0.214f, 1.52f)
                close()
            }
        }.build()
        return _Hearthisdotat!!
    }

@Suppress("ObjectPropertyName")
private var _Hearthisdotat: ImageVector? = null
