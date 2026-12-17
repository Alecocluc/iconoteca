package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Monero: ImageVector
    get() {
        if (_Monero != null) {
            return _Monero!!
        }
        _Monero = ImageVector.Builder(
            name = "Monero",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 384f)
                lineToRelative(108.4f, 0f)
                curveTo(425f, 455.9f, 346.1f, 504f, 256f, 504f)
                reflectiveCurveTo(87f, 455.9f, 43.6f, 384f)
                lineToRelative(108.4f, 0f)
                lineToRelative(0f, -127.8f)
                lineToRelative(104f, 104.8f)
                lineToRelative(104f, -105f)
                lineToRelative(0f, 128f)
                close()
                moveTo(96f, 336f)
                lineToRelative(0f, -208f)
                lineToRelative(159.4f, 159.4f)
                lineToRelative(160.6f, -159.4f)
                lineToRelative(0f, 208f)
                lineToRelative(74.8f, 0f)
                curveToRelative(8.5f, -25.1f, 13.2f, -52f, 13.2f, -80f)
                curveToRelative(0f, -137f, -111f, -248f, -248f, -248f)
                reflectiveCurveTo(8f, 119f, 8f, 256f)
                curveToRelative(0f, 28f, 4.6f, 54.9f, 13.2f, 80f)
                lineTo(96f, 336f)
                close()
            }
        }.build()
        return _Monero!!
    }

@Suppress("ObjectPropertyName")
private var _Monero: ImageVector? = null
