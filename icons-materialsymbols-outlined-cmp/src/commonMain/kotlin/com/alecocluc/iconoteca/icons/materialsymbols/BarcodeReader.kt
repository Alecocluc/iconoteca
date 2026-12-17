package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BarcodeReader: ImageVector
    get() {
        if (_BarcodeReader != null) {
            return _BarcodeReader!!
        }
        _BarcodeReader = ImageVector.Builder(
            name = "BarcodeReader",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                quadTo(180f, 840f, 144.5f, 793.5f)
                quadTo(109f, 747f, 124f, 690f)
                lineTo(196f, 418f)
                quadTo(163f, 397f, 141.5f, 361f)
                quadTo(120f, 325f, 120f, 280f)
                quadTo(120f, 214f, 167f, 167f)
                quadTo(214f, 120f, 280f, 120f)
                lineTo(632f, 120f)
                quadTo(666.12f, 120f, 683.56f, 148.5f)
                quadTo(701f, 177f, 686f, 207f)
                lineTo(586f, 407f)
                quadTo(577.63f, 422f, 563.56f, 431f)
                quadTo(549.49f, 440f, 532f, 440f)
                lineTo(438.67f, 440f)
                lineTo(426f, 490f)
                lineTo(440f, 490f)
                quadTo(452.75f, 490f, 461.38f, 498.62f)
                quadTo(470f, 507.25f, 470f, 520f)
                lineTo(470f, 600f)
                quadTo(470f, 612.75f, 461.38f, 621.37f)
                quadTo(452.75f, 630f, 440f, 630f)
                lineTo(388f, 630f)
                lineTo(356f, 752f)
                quadTo(345f, 791f, 313f, 815.5f)
                quadTo(281f, 840f, 240f, 840f)
                close()
                moveTo(240f, 780f)
                quadTo(260f, 780f, 276f, 768f)
                quadTo(292f, 756f, 297f, 736f)
                lineTo(378f, 440f)
                lineTo(253f, 440f)
                lineTo(182f, 705f)
                quadTo(174f, 734f, 192f, 757f)
                quadTo(210f, 780f, 240f, 780f)
                close()
                moveTo(280f, 380f)
                lineTo(532f, 380f)
                lineTo(632f, 180f)
                lineTo(280f, 180f)
                quadTo(238f, 180f, 209f, 209f)
                quadTo(180f, 238f, 180f, 280f)
                quadTo(180f, 322f, 209f, 351f)
                quadTo(238f, 380f, 280f, 380f)
                close()
                moveTo(765f, 187f)
                lineTo(748f, 151f)
                lineTo(875f, 93f)
                lineTo(891f, 130f)
                lineTo(765f, 187f)
                close()
                moveTo(875f, 467f)
                lineTo(748f, 410f)
                lineTo(765f, 373f)
                lineTo(891f, 431f)
                lineTo(875f, 467f)
                close()
                moveTo(770f, 300f)
                lineTo(770f, 260f)
                lineTo(910f, 260f)
                lineTo(910f, 300f)
                lineTo(770f, 300f)
                close()
                moveTo(406f, 280f)
                close()
                moveTo(316f, 440f)
                close()
            }
        }.build()
        return _BarcodeReader!!
    }

@Suppress("ObjectPropertyName")
private var _BarcodeReader: ImageVector? = null
