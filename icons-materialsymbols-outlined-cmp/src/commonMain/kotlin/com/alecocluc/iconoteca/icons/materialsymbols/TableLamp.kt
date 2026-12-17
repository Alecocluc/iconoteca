package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TableLamp: ImageVector
    get() {
        if (_TableLamp != null) {
            return _TableLamp!!
        }
        _TableLamp = ImageVector.Builder(
            name = "TableLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 840f)
                lineTo(520f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(520f, 840f)
                close()
                moveTo(191f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 180f)
                lineTo(278f, 180f)
                lineTo(191f, 380f)
                close()
                moveTo(650f, 740f)
                lineTo(650f, 320f)
                quadTo(650f, 298.75f, 635.63f, 284.37f)
                quadTo(621.25f, 270f, 600f, 270f)
                lineTo(440f, 270f)
                lineTo(440f, 410f)
                quadTo(440f, 422.75f, 431.38f, 431.37f)
                quadTo(422.75f, 440f, 410f, 440f)
                lineTo(145f, 440f)
                quadTo(128.26f, 440f, 119.13f, 426.5f)
                quadTo(110f, 413f, 117f, 398f)
                lineTo(223f, 156f)
                quadTo(231f, 139f, 245.55f, 129.5f)
                quadTo(260.1f, 120f, 278f, 120f)
                lineTo(380f, 120f)
                quadTo(404.75f, 120f, 422.38f, 137.62f)
                quadTo(440f, 155.25f, 440f, 180f)
                lineTo(440f, 210f)
                lineTo(600f, 210f)
                quadTo(645.83f, 210f, 677.92f, 242.08f)
                quadTo(710f, 274.17f, 710f, 320f)
                lineTo(710f, 740f)
                lineTo(650f, 740f)
                close()
                moveTo(191f, 380f)
                lineTo(380f, 380f)
                lineTo(191f, 380f)
                close()
            }
        }.build()
        return _TableLamp!!
    }

@Suppress("ObjectPropertyName")
private var _TableLamp: ImageVector? = null
