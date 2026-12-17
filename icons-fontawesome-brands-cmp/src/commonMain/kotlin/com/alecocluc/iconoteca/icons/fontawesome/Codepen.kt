package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Codepen: ImageVector
    get() {
        if (_Codepen != null) {
            return _Codepen!!
        }
        _Codepen = ImageVector.Builder(
            name = "Codepen",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(502.3f, 159.7f)
                lineToRelative(-234f, -156f)
                curveToRelative(-8f, -4.9f, -16.5f, -5f, -24.6f, 0f)
                lineToRelative(-234f, 156f)
                curveToRelative(-6f, 4f, -9.7f, 11.1f, -9.7f, 18.3f)
                lineTo(0f, 334f)
                curveToRelative(0f, 7.1f, 3.7f, 14.3f, 9.7f, 18.3f)
                lineToRelative(234f, 156f)
                curveToRelative(8f, 4.9f, 16.5f, 5f, 24.6f, 0f)
                lineToRelative(234f, -156f)
                curveToRelative(6f, -4f, 9.7f, -11.1f, 9.7f, -18.3f)
                lineToRelative(0f, -156f)
                curveToRelative(0f, -7.1f, -3.7f, -14.3f, -9.7f, -18.3f)
                close()
                moveTo(278f, 63.1f)
                lineToRelative(172.3f, 114.9f)
                lineToRelative(-76.9f, 51.4f)
                lineToRelative(-95.4f, -63.7f)
                lineToRelative(0f, -102.6f)
                close()
                moveToRelative(-44f, 0f)
                lineTo(234f, 165.7f)
                lineTo(138.6f, 229.4f)
                lineTo(61.7f, 178f)
                lineTo(234f, 63.1f)
                close()
                moveTo(44f, 219.1f)
                lineTo(99.1f, 256f)
                lineTo(44f, 292.8f)
                lineTo(44f, 219.1f)
                close()
                moveTo(234f, 448.8f)
                lineTo(61.7f, 334f)
                lineTo(138.6f, 282.6f)
                lineTo(234f, 346.3f)
                lineTo(234f, 448.8f)
                close()
                moveTo(256f, 308f)
                lineToRelative(-77.7f, -52f)
                lineToRelative(77.7f, -52f)
                lineToRelative(77.7f, 52f)
                lineToRelative(-77.7f, 52f)
                close()
                moveToRelative(22f, 140.9f)
                lineToRelative(0f, -102.6f)
                lineToRelative(95.4f, -63.7f)
                lineToRelative(76.9f, 51.4f)
                lineToRelative(-172.3f, 114.9f)
                close()
                moveToRelative(190f, -156f)
                lineToRelative(-55.1f, -36.9f)
                lineToRelative(55.1f, -36.9f)
                lineToRelative(0f, 73.7f)
                close()
            }
        }.build()
        return _Codepen!!
    }

@Suppress("ObjectPropertyName")
private var _Codepen: ImageVector? = null
