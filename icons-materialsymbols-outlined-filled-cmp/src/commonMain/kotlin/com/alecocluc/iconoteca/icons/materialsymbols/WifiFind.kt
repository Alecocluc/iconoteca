package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiFind: ImageVector
    get() {
        if (_WifiFind != null) {
            return _WifiFind!!
        }
        _WifiFind = ImageVector.Builder(
            name = "WifiFind",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(95f, 267f, 219f, 213.5f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 741.5f, 213.5f)
                quadTo(866f, 267f, 960f, 360f)
                lineTo(863f, 457f)
                quadTo(836f, 410f, 788f, 380f)
                quadTo(740f, 350f, 680f, 350f)
                quadTo(592f, 350f, 531f, 411f)
                quadTo(470f, 472f, 470f, 560f)
                quadTo(470f, 619f, 499.5f, 666.5f)
                quadTo(529f, 714f, 577f, 743f)
                lineTo(480f, 840f)
                close()
                moveTo(872f, 792f)
                lineTo(763f, 683f)
                quadTo(745f, 696f, 724f, 703f)
                quadTo(703f, 710f, 680f, 710f)
                quadTo(618f, 710f, 574f, 666f)
                quadTo(530f, 622f, 530f, 560f)
                quadTo(530f, 498f, 574f, 454f)
                quadTo(618f, 410f, 680f, 410f)
                quadTo(742f, 410f, 786f, 454f)
                quadTo(830f, 498f, 830f, 560f)
                quadTo(830f, 583f, 823.5f, 604f)
                quadTo(817f, 625f, 803f, 639f)
                lineTo(914f, 750f)
                lineTo(872f, 792f)
                close()
                moveTo(743.5f, 623.5f)
                quadTo(770f, 597f, 770f, 560f)
                quadTo(770f, 523f, 743.5f, 496.5f)
                quadTo(717f, 470f, 680f, 470f)
                quadTo(643f, 470f, 616.5f, 496.5f)
                quadTo(590f, 523f, 590f, 560f)
                quadTo(590f, 597f, 616.5f, 623.5f)
                quadTo(643f, 650f, 680f, 650f)
                quadTo(717f, 650f, 743.5f, 623.5f)
                close()
            }
        }.build()
        return _WifiFind!!
    }

@Suppress("ObjectPropertyName")
private var _WifiFind: ImageVector? = null
