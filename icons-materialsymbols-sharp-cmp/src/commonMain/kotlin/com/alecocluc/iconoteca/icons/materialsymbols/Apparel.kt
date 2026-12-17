package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Apparel: ImageVector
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
                lineTo(154f, 445f)
                lineTo(52f, 269f)
                lineTo(307f, 120f)
                lineTo(395f, 120f)
                lineTo(395f, 159f)
                quadTo(395f, 197f, 419f, 221f)
                quadTo(443f, 245f, 481f, 245f)
                quadTo(519f, 245f, 542.5f, 221f)
                quadTo(566f, 197f, 566f, 159f)
                lineTo(566f, 120f)
                lineTo(654f, 120f)
                lineTo(909f, 269f)
                lineTo(803f, 449f)
                lineTo(707f, 389f)
                lineTo(707f, 840f)
                lineTo(250f, 840f)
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
