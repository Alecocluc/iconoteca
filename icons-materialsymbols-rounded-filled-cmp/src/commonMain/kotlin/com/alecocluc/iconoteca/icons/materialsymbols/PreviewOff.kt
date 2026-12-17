package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PreviewOff: ImageVector
    get() {
        if (_PreviewOff != null) {
            return _PreviewOff!!
        }
        _PreviewOff = ImageVector.Builder(
            name = "PreviewOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 675f)
                quadTo(400f, 675f, 337f, 632f)
                quadTo(274f, 589f, 245f, 520f)
                quadTo(264f, 474f, 299.5f, 439.5f)
                quadTo(335f, 405f, 382f, 385f)
                lineTo(421f, 424f)
                quadTo(383f, 435f, 351.5f, 460f)
                quadTo(320f, 485f, 300f, 520f)
                quadTo(327f, 569f, 375f, 597f)
                quadTo(423f, 625f, 480f, 625f)
                quadTo(510f, 625f, 538.5f, 617f)
                quadTo(567f, 609f, 591f, 594f)
                lineTo(626f, 629f)
                quadTo(595f, 651f, 558f, 663f)
                quadTo(521f, 675f, 480f, 675f)
                close()
                moveTo(671f, 589f)
                lineTo(636f, 554f)
                quadTo(643f, 546f, 649f, 537.5f)
                quadTo(655f, 529f, 660f, 520f)
                quadTo(635f, 475f, 592.5f, 448f)
                quadTo(550f, 421f, 498f, 416f)
                lineTo(449f, 367f)
                quadTo(534f, 356f, 608f, 398.5f)
                quadTo(682f, 441f, 715f, 520f)
                quadTo(707f, 540f, 696f, 557f)
                quadTo(685f, 574f, 671f, 589f)
                close()
                moveTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 209f)
                lineTo(87f, 176f)
                quadTo(78f, 167f, 78.5f, 154.5f)
                quadTo(79f, 142f, 88f, 133f)
                quadTo(97f, 124f, 109.5f, 124f)
                quadTo(122f, 124f, 131f, 133f)
                lineTo(837f, 840f)
                quadTo(846f, 849f, 846f, 861f)
                quadTo(846f, 873f, 837f, 882f)
                quadTo(828f, 891f, 815.5f, 891f)
                quadTo(803f, 891f, 794f, 882f)
                lineTo(751f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(691f, 780f)
                lineTo(180f, 268f)
                lineTo(180f, 780f)
                close()
                moveTo(840f, 758f)
                lineTo(780f, 698f)
                lineTo(780f, 277f)
                lineTo(359f, 277f)
                lineTo(202f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 758f)
                close()
            }
        }.build()
        return _PreviewOff!!
    }

@Suppress("ObjectPropertyName")
private var _PreviewOff: ImageVector? = null
