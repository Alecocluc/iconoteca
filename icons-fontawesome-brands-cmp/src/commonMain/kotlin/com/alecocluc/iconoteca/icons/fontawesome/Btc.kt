package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Btc: ImageVector
    get() {
        if (_Btc != null) {
            return _Btc!!
        }
        _Btc = ImageVector.Builder(
            name = "Btc",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310.4f, 242.6f)
                curveToRelative(27.7f, -14.2f, 45.4f, -39.4f, 41.3f, -81.3f)
                curveToRelative(-5.4f, -57.4f, -52.5f, -76.6f, -114.8f, -81.9f)
                lineToRelative(0f, -79.4f)
                lineToRelative(-48.5f, 0f)
                lineToRelative(0f, 77.2f)
                curveToRelative(-12.6f, 0f, -25.5f, 0.3f, -38.4f, 0.6f)
                lineToRelative(0f, -77.8f)
                lineToRelative(-48.5f, 0f)
                lineToRelative(0f, 79.4f)
                curveToRelative(-17.8f, 0.5f, -38.6f, 0.3f, -97.4f, 0f)
                lineToRelative(0f, 51.7f)
                curveToRelative(38.3f, -0.7f, 58.4f, -3.1f, 63f, 21.4f)
                lineToRelative(0f, 217.4f)
                curveToRelative(-2.9f, 19.5f, -18.5f, 16.7f, -53.3f, 16.1f)
                lineTo(4f, 443.7f)
                curveToRelative(88.5f, 0f, 97.4f, 0.3f, 97.4f, 0.3f)
                lineToRelative(0f, 68f)
                lineToRelative(48.5f, 0f)
                lineToRelative(0f, -67.1f)
                curveToRelative(13.2f, 0.3f, 26.2f, 0.3f, 38.4f, 0.3f)
                lineToRelative(0f, 66.7f)
                lineToRelative(48.5f, 0f)
                lineToRelative(0f, -68f)
                curveToRelative(81.3f, -4.4f, 135.6f, -24.9f, 142.9f, -101.5f)
                curveToRelative(5.7f, -61.4f, -23.3f, -88.9f, -69.3f, -99.9f)
                close()
                moveTo(150.8f, 134.6f)
                curveToRelative(27.4f, 0f, 113.1f, -8.5f, 113.1f, 48.5f)
                curveToRelative(0f, 54.5f, -85.7f, 48.2f, -113.1f, 48.2f)
                lineToRelative(0f, -96.7f)
                close()
                moveToRelative(0f, 251.8f)
                lineToRelative(0f, -106.5f)
                curveToRelative(32.8f, 0f, 133.1f, -9.1f, 133.1f, 53.3f)
                curveToRelative(0f, 60.2f, -100.4f, 53.3f, -133.1f, 53.3f)
                close()
            }
        }.build()
        return _Btc!!
    }

@Suppress("ObjectPropertyName")
private var _Btc: ImageVector? = null
