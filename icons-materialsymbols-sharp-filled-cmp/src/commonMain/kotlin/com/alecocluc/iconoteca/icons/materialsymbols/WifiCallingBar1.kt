package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WifiCallingBar1: ImageVector
    get() {
        if (_WifiCallingBar1 != null) {
            return _WifiCallingBar1!!
        }
        _WifiCallingBar1 = ImageVector.Builder(
            name = "WifiCallingBar1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 840f)
                quadTo(672f, 840f, 555f, 783.5f)
                quadTo(438f, 727f, 336f, 625f)
                quadTo(233f, 523f, 176.5f, 406f)
                quadTo(120f, 289f, 120f, 180f)
                lineTo(120f, 120f)
                lineTo(335f, 120f)
                lineTo(375f, 309f)
                lineTo(258f, 428f)
                quadTo(286f, 473f, 315.5f, 511.5f)
                quadTo(345f, 550f, 377f, 582f)
                quadTo(413f, 618f, 454f, 649.5f)
                quadTo(495f, 681f, 542f, 707f)
                lineTo(659f, 586f)
                lineTo(840f, 625f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(631.5f, 407.5f)
                quadTo(620f, 396f, 620f, 379f)
                quadTo(620f, 362f, 631.5f, 350.5f)
                quadTo(643f, 339f, 660f, 339f)
                quadTo(677f, 339f, 688.5f, 350.5f)
                quadTo(700f, 362f, 700f, 379f)
                quadTo(700f, 396f, 688.5f, 407.5f)
                quadTo(677f, 419f, 660f, 419f)
                quadTo(643f, 419f, 631.5f, 407.5f)
                close()
            }
        }.build()
        return _WifiCallingBar1!!
    }

@Suppress("ObjectPropertyName")
private var _WifiCallingBar1: ImageVector? = null
