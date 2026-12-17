package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Wifi: ImageVector
    get() {
        if (_Wifi != null) {
            return _Wifi!!
        }
        _Wifi = ImageVector.Builder(
            name = "Wifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 603f)
                lineTo(169f, 540f)
                quadTo(232f, 477f, 311.5f, 438.5f)
                quadTo(391f, 400f, 480f, 400f)
                quadTo(569f, 400f, 648.5f, 438.5f)
                quadTo(728f, 477f, 791f, 540f)
                lineTo(728f, 603f)
                quadTo(677f, 552f, 614f, 521f)
                quadTo(551f, 490f, 480f, 490f)
                quadTo(409f, 490f, 346f, 521f)
                quadTo(283f, 552f, 232f, 603f)
                close()
                moveTo(63f, 434f)
                lineTo(0f, 371f)
                quadTo(96f, 273f, 219.5f, 216.5f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 740.5f, 216.5f)
                quadTo(864f, 273f, 960f, 371f)
                lineTo(897f, 434f)
                quadTo(811f, 352f, 704.5f, 301f)
                quadTo(598f, 250f, 480f, 250f)
                quadTo(362f, 250f, 255.5f, 301f)
                quadTo(149f, 352f, 63f, 434f)
                close()
                moveTo(480f, 851f)
                lineTo(332f, 702f)
                quadTo(361f, 673f, 399.5f, 656.5f)
                quadTo(438f, 640f, 480f, 640f)
                quadTo(522f, 640f, 560.5f, 656.5f)
                quadTo(599f, 673f, 628f, 702f)
                lineTo(480f, 851f)
                close()
            }
        }.build()
        return _Wifi!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi: ImageVector? = null
