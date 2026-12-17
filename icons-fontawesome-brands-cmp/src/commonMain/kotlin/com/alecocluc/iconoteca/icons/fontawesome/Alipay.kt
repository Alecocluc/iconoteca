package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Alipay: ImageVector
    get() {
        if (_Alipay != null) {
            return _Alipay!!
        }
        _Alipay = ImageVector.Builder(
            name = "Alipay",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377.7f, 32f)
                lineTo(70.3f, 32f)
                curveTo(31.4f, 32f, 0f, 63.4f, 0f, 102.3f)
                lineTo(0f, 409.7f)
                curveTo(0f, 448.6f, 31.4f, 480f, 70.3f, 480f)
                lineToRelative(307.5f, 0f)
                curveToRelative(38.5f, 0f, 69.8f, -31.1f, 70.3f, -69.6f)
                curveToRelative(-46f, -25.6f, -110.6f, -60.3f, -171.6f, -88.4f)
                curveToRelative(-32.1f, 44f, -84.1f, 81f, -148.6f, 81f)
                curveToRelative(-70.6f, 0f, -93.7f, -45.3f, -97f, -76.4f)
                curveToRelative(-4f, -39f, 14.9f, -81.5f, 99.5f, -81.5f)
                curveToRelative(35.4f, 0f, 79.4f, 10.2f, 127.1f, 25f)
                curveToRelative(16.5f, -30.1f, 26.5f, -60.3f, 26.5f, -60.3f)
                lineToRelative(-178.2f, 0f)
                lineToRelative(0f, -16.7f)
                lineToRelative(92.1f, 0f)
                lineToRelative(0f, -31.2f)
                lineToRelative(-109.4f, 0f)
                lineToRelative(0f, -19f)
                lineToRelative(109.4f, 0f)
                lineToRelative(0f, -50.4f)
                lineToRelative(50.9f, 0f)
                lineToRelative(0f, 50.4f)
                lineToRelative(109.4f, 0f)
                lineToRelative(0f, 19f)
                lineToRelative(-109.4f, 0f)
                lineToRelative(0f, 31.2f)
                lineToRelative(88.8f, 0f)
                reflectiveCurveToRelative(-15.2f, 46.6f, -38.3f, 90.9f)
                curveToRelative(48.9f, 16.7f, 100f, 36f, 148.6f, 52.7f)
                lineToRelative(0f, -234.4f)
                curveToRelative(0.2f, -38.7f, -31.2f, -70.3f, -69.9f, -70.3f)
                close()
                moveTo(47.3f, 323f)
                curveToRelative(1f, 20.2f, 10.2f, 53.7f, 69.9f, 53.7f)
                curveToRelative(52.1f, 0f, 92.6f, -39.7f, 117.9f, -72.9f)
                curveToRelative(-44.6f, -18.7f, -84.5f, -31.4f, -109.4f, -31.4f)
                curveToRelative(-67.4f, 0f, -79.4f, 33.1f, -78.4f, 50.6f)
                close()
            }
        }.build()
        return _Alipay!!
    }

@Suppress("ObjectPropertyName")
private var _Alipay: ImageVector? = null
