package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.OilBarrel: ImageVector
    get() {
        if (_OilBarrel != null) {
            return _OilBarrel!!
        }
        _OilBarrel = ImageVector.Builder(
            name = "OilBarrel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(200f, 450f)
                lineTo(200f, 180f)
                lineTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(760f, 180f)
                lineTo(760f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(760f, 510f)
                lineTo(760f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(260f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 510f)
                lineTo(670f, 510f)
                lineTo(670f, 450f)
                lineTo(700f, 450f)
                lineTo(700f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 450f)
                lineTo(290f, 450f)
                lineTo(290f, 510f)
                lineTo(260f, 510f)
                lineTo(260f, 780f)
                close()
                moveTo(558f, 595.36f)
                quadTo(590f, 563.71f, 590f, 518.77f)
                quadTo(590f, 483f, 569.38f, 457.35f)
                quadTo(548.75f, 431.7f, 480f, 352f)
                quadTo(411.25f, 430.93f, 390.63f, 457.08f)
                quadTo(370f, 483.24f, 370f, 519.03f)
                quadTo(370f, 564f, 402.12f, 595.5f)
                quadTo(434.24f, 627f, 480.12f, 627f)
                quadTo(526f, 627f, 558f, 595.36f)
                close()
                moveTo(260f, 780f)
                lineTo(260f, 180f)
                lineTo(260f, 780f)
                close()
            }
        }.build()
        return _OilBarrel!!
    }

@Suppress("ObjectPropertyName")
private var _OilBarrel: ImageVector? = null
