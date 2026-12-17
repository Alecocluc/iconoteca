package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DominoMask: ImageVector
    get() {
        if (_DominoMask != null) {
            return _DominoMask!!
        }
        _DominoMask = ImageVector.Builder(
            name = "DominoMask",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(312f, 720f)
                quadTo(261f, 720f, 214.5f, 702f)
                quadTo(168f, 684f, 131f, 649f)
                quadTo(83f, 604f, 61.5f, 542.5f)
                quadTo(40f, 481f, 40f, 415f)
                quadTo(40f, 337f, 78f, 288.5f)
                quadTo(116f, 240f, 189f, 240f)
                quadTo(203f, 240f, 215.5f, 242.5f)
                quadTo(228f, 245f, 241f, 250f)
                lineTo(480f, 339f)
                lineTo(719f, 250f)
                quadTo(732f, 245f, 744.5f, 242.5f)
                quadTo(757f, 240f, 771f, 240f)
                quadTo(844f, 240f, 882f, 288.5f)
                quadTo(920f, 337f, 920f, 415f)
                quadTo(920f, 481f, 898.5f, 542.5f)
                quadTo(877f, 604f, 829f, 649f)
                quadTo(792f, 684f, 745.5f, 702f)
                quadTo(699f, 720f, 648f, 720f)
                quadTo(582f, 720f, 536f, 690f)
                lineTo(490f, 660f)
                lineTo(470f, 660f)
                lineTo(424f, 690f)
                quadTo(378f, 720f, 312f, 720f)
                close()
                moveTo(349f, 560f)
                quadTo(378f, 560f, 395f, 546.5f)
                quadTo(412f, 533f, 412f, 510f)
                quadTo(412f, 471f, 360f, 435.5f)
                quadTo(308f, 400f, 251f, 400f)
                quadTo(222f, 400f, 205f, 413.5f)
                quadTo(188f, 427f, 188f, 450f)
                quadTo(188f, 489f, 240f, 524.5f)
                quadTo(292f, 560f, 349f, 560f)
                close()
                moveTo(611f, 560f)
                quadTo(668f, 560f, 720f, 524.5f)
                quadTo(772f, 489f, 772f, 450f)
                quadTo(772f, 426f, 755.5f, 413f)
                quadTo(739f, 400f, 709f, 400f)
                quadTo(652f, 400f, 600f, 435.5f)
                quadTo(548f, 471f, 548f, 510f)
                quadTo(548f, 533f, 564.5f, 546.5f)
                quadTo(581f, 560f, 611f, 560f)
                close()
            }
        }.build()
        return _DominoMask!!
    }

@Suppress("ObjectPropertyName")
private var _DominoMask: ImageVector? = null
