package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeatPump: ImageVector
    get() {
        if (_HeatPump != null) {
            return _HeatPump!!
        }
        _HeatPump = ImageVector.Builder(
            name = "HeatPump",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(460f, 689f)
                lineTo(460f, 528f)
                lineTo(346f, 642f)
                quadTo(369f, 663f, 398.5f, 675f)
                quadTo(428f, 687f, 460f, 689f)
                close()
                moveTo(500f, 689f)
                quadTo(532f, 687f, 561f, 674.5f)
                quadTo(590f, 662f, 614f, 642f)
                lineTo(500f, 528f)
                lineTo(500f, 689f)
                close()
                moveTo(642f, 614f)
                quadTo(663f, 590f, 675f, 561f)
                quadTo(687f, 532f, 689f, 500f)
                lineTo(528f, 500f)
                lineTo(642f, 614f)
                close()
                moveTo(528f, 460f)
                lineTo(690f, 460f)
                quadTo(688f, 428f, 675f, 399.5f)
                quadTo(662f, 371f, 642f, 346f)
                lineTo(528f, 460f)
                close()
                moveTo(500f, 432f)
                lineTo(614f, 318f)
                quadTo(590f, 298f, 561f, 285.5f)
                quadTo(532f, 273f, 500f, 271f)
                lineTo(500f, 432f)
                close()
                moveTo(501.5f, 501.5f)
                quadTo(510f, 493f, 510f, 480f)
                quadTo(510f, 467f, 501.5f, 458.5f)
                quadTo(493f, 450f, 480f, 450f)
                quadTo(467f, 450f, 458.5f, 458.5f)
                quadTo(450f, 467f, 450f, 480f)
                quadTo(450f, 493f, 458.5f, 501.5f)
                quadTo(467f, 510f, 480f, 510f)
                quadTo(493f, 510f, 501.5f, 501.5f)
                close()
                moveTo(460f, 432f)
                lineTo(460f, 271f)
                quadTo(428f, 272f, 399f, 285f)
                quadTo(370f, 298f, 346f, 318f)
                lineTo(460f, 432f)
                close()
                moveTo(271f, 460f)
                lineTo(432f, 460f)
                lineTo(318f, 346f)
                quadTo(298f, 370f, 285.5f, 399f)
                quadTo(273f, 428f, 271f, 460f)
                close()
                moveTo(318f, 614f)
                lineTo(432f, 500f)
                lineTo(271f, 500f)
                quadTo(273f, 532f, 285f, 561f)
                quadTo(297f, 590f, 318f, 614f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _HeatPump!!
    }

@Suppress("ObjectPropertyName")
private var _HeatPump: ImageVector? = null
