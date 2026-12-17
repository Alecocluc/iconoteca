package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExportNotes: ImageVector
    get() {
        if (_ExportNotes != null) {
            return _ExportNotes!!
        }
        _ExportNotes = ImageVector.Builder(
            name = "ExportNotes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(661f, 824f)
                lineTo(778f, 707f)
                lineTo(778f, 806f)
                lineTo(808f, 806f)
                lineTo(808f, 656f)
                lineTo(658f, 656f)
                lineTo(658f, 686f)
                lineTo(757f, 686f)
                lineTo(640f, 803f)
                lineTo(661f, 824f)
                close()
                moveTo(733f, 919f)
                quadTo(655f, 919f, 600f, 863.5f)
                quadTo(545f, 808f, 545f, 732f)
                quadTo(545f, 654f, 600f, 598.5f)
                quadTo(655f, 543f, 733f, 543f)
                quadTo(810f, 543f, 865.5f, 598.5f)
                quadTo(921f, 654f, 921f, 732f)
                quadTo(921f, 808f, 865.5f, 863.5f)
                quadTo(810f, 919f, 733f, 919f)
                close()
                moveTo(280f, 340f)
                lineTo(680f, 340f)
                lineTo(680f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                close()
                moveTo(510f, 840f)
                lineTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 509f)
                quadTo(815f, 496f, 788f, 490f)
                quadTo(761f, 484f, 733f, 484f)
                quadTo(719f, 484f, 706f, 485.5f)
                quadTo(693f, 487f, 680f, 490f)
                lineTo(680f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                lineTo(624f, 510f)
                quadTo(588f, 528f, 559.5f, 556.5f)
                quadTo(531f, 585f, 513f, 620f)
                lineTo(280f, 620f)
                lineTo(280f, 680f)
                lineTo(491f, 680f)
                quadTo(488f, 693f, 486.5f, 706f)
                quadTo(485f, 719f, 485f, 733f)
                quadTo(485f, 762f, 491f, 788f)
                quadTo(497f, 814f, 510f, 840f)
                close()
            }
        }.build()
        return _ExportNotes!!
    }

@Suppress("ObjectPropertyName")
private var _ExportNotes: ImageVector? = null
