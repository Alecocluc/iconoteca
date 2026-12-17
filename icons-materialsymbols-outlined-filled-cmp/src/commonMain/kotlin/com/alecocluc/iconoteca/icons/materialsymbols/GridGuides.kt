package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GridGuides: ImageVector
    get() {
        if (_GridGuides != null) {
            return _GridGuides!!
        }
        _GridGuides = ImageVector.Builder(
            name = "GridGuides",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 780f)
                lineTo(737f, 780f)
                lineTo(620f, 663f)
                quadTo(591f, 686f, 555.5f, 698f)
                quadTo(520f, 710f, 480f, 710f)
                quadTo(440f, 710f, 404.5f, 697.5f)
                quadTo(369f, 685f, 340f, 662f)
                lineTo(222f, 780f)
                close()
                moveTo(180f, 737f)
                lineTo(297f, 620f)
                quadTo(274f, 591f, 262f, 555.5f)
                quadTo(250f, 520f, 250f, 480f)
                quadTo(250f, 440f, 262.5f, 404.5f)
                quadTo(275f, 369f, 298f, 340f)
                lineTo(180f, 222f)
                lineTo(180f, 737f)
                close()
                moveTo(340f, 577f)
                lineTo(438f, 480f)
                lineTo(341f, 383f)
                quadTo(327f, 404f, 318.5f, 428.5f)
                quadTo(310f, 453f, 310f, 480f)
                quadTo(310f, 507f, 318f, 531.5f)
                quadTo(326f, 556f, 340f, 577f)
                close()
                moveTo(531.5f, 642f)
                quadTo(556f, 634f, 577f, 620f)
                lineTo(480f, 522f)
                lineTo(383f, 619f)
                quadTo(404f, 633f, 428.5f, 641.5f)
                quadTo(453f, 650f, 480f, 650f)
                quadTo(507f, 650f, 531.5f, 642f)
                close()
                moveTo(480f, 437f)
                lineTo(577f, 341f)
                quadTo(556f, 327f, 531.5f, 318.5f)
                quadTo(507f, 310f, 480f, 310f)
                quadTo(453f, 310f, 428f, 318f)
                quadTo(403f, 326f, 383f, 340f)
                lineTo(480f, 437f)
                close()
                moveTo(620f, 577f)
                quadTo(634f, 557f, 642f, 532f)
                quadTo(650f, 507f, 650f, 480f)
                quadTo(650f, 453f, 641.5f, 428.5f)
                quadTo(633f, 404f, 619f, 383f)
                lineTo(522f, 479f)
                lineTo(620f, 577f)
                close()
                moveTo(780f, 737f)
                lineTo(780f, 222f)
                lineTo(662f, 340f)
                quadTo(685f, 369f, 697.5f, 404.5f)
                quadTo(710f, 440f, 710f, 480f)
                quadTo(710f, 520f, 698f, 555.5f)
                quadTo(686f, 591f, 663f, 620f)
                lineTo(780f, 737f)
                close()
                moveTo(620f, 298f)
                lineTo(738f, 180f)
                lineTo(223f, 180f)
                lineTo(340f, 297f)
                quadTo(369f, 274f, 404.5f, 262f)
                quadTo(440f, 250f, 480f, 250f)
                quadTo(520f, 250f, 555.5f, 262.5f)
                quadTo(591f, 275f, 620f, 298f)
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
        return _GridGuides!!
    }

@Suppress("ObjectPropertyName")
private var _GridGuides: ImageVector? = null
