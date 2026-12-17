package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SourceNotes: ImageVector
    get() {
        if (_SourceNotes != null) {
            return _SourceNotes!!
        }
        _SourceNotes = ImageVector.Builder(
            name = "SourceNotes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(280f, 340f)
                lineTo(680f, 340f)
                lineTo(680f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                close()
                moveTo(280f, 510f)
                lineTo(506f, 510f)
                quadTo(523.91f, 491.91f, 544.96f, 476.45f)
                quadTo(566f, 461f, 589f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                close()
                moveTo(280f, 680f)
                lineTo(422.66f, 680f)
                quadTo(425f, 664f, 428.47f, 649.08f)
                quadTo(431.95f, 634.17f, 437f, 620f)
                lineTo(280f, 620f)
                lineTo(280f, 680f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 445f)
                quadTo(826f, 439f, 811f, 434f)
                quadTo(796f, 429f, 780f, 426f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(426f, 780f)
                quadTo(429f, 796f, 434f, 811f)
                quadTo(439f, 826f, 445f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(720f, 920f)
                quadTo(647f, 920f, 592.5f, 874.5f)
                quadTo(538f, 829f, 524f, 760f)
                lineTo(586f, 760f)
                quadTo(599f, 804f, 635.5f, 832f)
                quadTo(672f, 860f, 720f, 860f)
                quadTo(778f, 860f, 819f, 819f)
                quadTo(860f, 778f, 860f, 720f)
                quadTo(860f, 662f, 819f, 621f)
                quadTo(778f, 580f, 720f, 580f)
                quadTo(691f, 580f, 666f, 590.5f)
                quadTo(641f, 601f, 622f, 620f)
                lineTo(680f, 620f)
                lineTo(680f, 680f)
                lineTo(520f, 680f)
                lineTo(520f, 520f)
                lineTo(580f, 520f)
                lineTo(580f, 577f)
                quadTo(607f, 551f, 643f, 535.5f)
                quadTo(679f, 520f, 720f, 520f)
                quadTo(803f, 520f, 861.5f, 578.5f)
                quadTo(920f, 637f, 920f, 720f)
                quadTo(920f, 803f, 861.5f, 861.5f)
                quadTo(803f, 920f, 720f, 920f)
                close()
            }
        }.build()
        return _SourceNotes!!
    }

@Suppress("ObjectPropertyName")
private var _SourceNotes: ImageVector? = null
