package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Apparel: ImageVector
    get() {
        if (_Apparel != null) {
            return _Apparel!!
        }
        _Apparel = ImageVector.Builder(
            name = "Apparel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 391f)
                lineTo(187f, 426f)
                quadTo(173f, 434f, 157.5f, 430.5f)
                quadTo(142f, 427f, 136f, 414f)
                lineTo(67f, 295f)
                quadTo(59f, 281f, 62.5f, 271f)
                quadTo(66f, 261f, 79f, 253f)
                lineTo(307f, 120f)
                lineTo(371f, 120f)
                quadTo(382f, 120f, 388.5f, 126.5f)
                quadTo(395f, 133f, 395f, 144f)
                lineTo(395f, 159f)
                quadTo(395f, 197f, 419f, 221f)
                quadTo(443f, 245f, 481f, 245f)
                quadTo(519f, 245f, 542.5f, 221f)
                quadTo(566f, 197f, 566f, 159f)
                lineTo(566f, 144f)
                quadTo(566f, 133f, 572.5f, 126.5f)
                quadTo(579f, 120f, 590f, 120f)
                lineTo(654f, 120f)
                lineTo(882f, 253f)
                quadTo(895f, 261f, 898f, 271f)
                quadTo(901f, 281f, 894f, 295f)
                lineTo(824f, 414f)
                quadTo(818f, 427f, 799f, 431f)
                quadTo(780f, 435f, 769f, 428f)
                lineTo(707f, 389f)
                lineTo(707f, 801f)
                quadTo(707f, 817f, 695f, 828.5f)
                quadTo(683f, 840f, 667f, 840f)
                lineTo(289f, 840f)
                quadTo(273f, 840f, 261.5f, 828.5f)
                quadTo(250f, 817f, 250f, 801f)
                lineTo(250f, 391f)
                close()
                moveTo(310f, 289f)
                lineTo(310f, 780f)
                lineTo(647f, 780f)
                lineTo(647f, 289f)
                lineTo(785f, 366f)
                lineTo(830f, 288f)
                lineTo(643f, 181f)
                lineTo(625f, 181f)
                quadTo(617f, 235f, 577.5f, 270f)
                quadTo(538f, 305f, 481f, 305f)
                quadTo(424f, 305f, 384f, 270f)
                quadTo(344f, 235f, 336f, 181f)
                lineTo(318f, 181f)
                lineTo(131f, 288f)
                lineTo(176f, 366f)
                lineTo(310f, 289f)
                close()
                moveTo(481f, 480f)
                close()
            }
        }.build()
        return _Apparel!!
    }

@Suppress("ObjectPropertyName")
private var _Apparel: ImageVector? = null
