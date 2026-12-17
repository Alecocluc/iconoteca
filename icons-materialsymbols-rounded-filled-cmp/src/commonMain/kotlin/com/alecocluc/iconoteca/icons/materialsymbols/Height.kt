package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Height: ImageVector
    get() {
        if (_Height != null) {
            return _Height!!
        }
        _Height = ImageVector.Builder(
            name = "Height",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 725f)
                lineTo(450f, 235f)
                lineTo(383f, 301f)
                quadTo(374f, 310f, 362f, 310f)
                quadTo(350f, 310f, 341f, 301f)
                quadTo(332f, 292f, 332f, 280f)
                quadTo(332f, 268f, 341f, 259f)
                lineTo(459f, 141f)
                quadTo(464f, 136f, 469f, 134f)
                quadTo(474f, 132f, 480f, 132f)
                quadTo(486f, 132f, 491f, 134f)
                quadTo(496f, 136f, 501f, 141f)
                lineTo(619f, 259f)
                quadTo(628f, 268f, 628f, 280f)
                quadTo(628f, 292f, 619f, 301f)
                quadTo(610f, 310f, 597.5f, 310f)
                quadTo(585f, 310f, 576f, 301f)
                lineTo(510f, 235f)
                lineTo(510f, 725f)
                lineTo(577f, 659f)
                quadTo(586f, 651f, 598f, 650.5f)
                quadTo(610f, 650f, 619f, 659f)
                quadTo(628f, 668f, 628f, 680f)
                quadTo(628f, 692f, 619f, 701f)
                lineTo(501f, 819f)
                quadTo(496f, 824f, 491f, 826f)
                quadTo(486f, 828f, 480f, 828f)
                quadTo(474f, 828f, 469f, 826f)
                quadTo(464f, 824f, 459f, 819f)
                lineTo(341f, 701f)
                quadTo(332f, 692f, 332f, 680f)
                quadTo(332f, 668f, 341f, 659f)
                quadTo(350f, 650f, 362f, 650.5f)
                quadTo(374f, 651f, 383f, 659f)
                lineTo(450f, 725f)
                close()
            }
        }.build()
        return _Height!!
    }

@Suppress("ObjectPropertyName")
private var _Height: ImageVector? = null
