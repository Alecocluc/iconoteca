package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HistoryOff: ImageVector
    get() {
        if (_HistoryOff != null) {
            return _HistoryOff!!
        }
        _HistoryOff = ImageVector.Builder(
            name = "HistoryOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(771f, 690f)
                lineTo(728f, 647f)
                quadTo(753f, 610f, 766.5f, 566.5f)
                quadTo(780f, 523f, 780f, 475f)
                quadTo(780f, 351f, 691f, 265.5f)
                quadTo(602f, 180f, 477f, 180f)
                quadTo(432f, 180f, 390.5f, 193.5f)
                quadTo(349f, 207f, 313f, 232f)
                lineTo(270f, 189f)
                quadTo(315f, 157f, 367.5f, 138.5f)
                quadTo(420f, 120f, 477f, 120f)
                quadTo(552f, 120f, 618f, 148f)
                quadTo(684f, 176f, 733.5f, 224.5f)
                quadTo(783f, 273f, 811.5f, 338f)
                quadTo(840f, 403f, 840f, 478f)
                quadTo(840f, 538f, 821.5f, 591.5f)
                quadTo(803f, 645f, 771f, 690f)
                close()
                moveTo(511f, 430f)
                lineTo(451f, 370f)
                lineTo(451f, 277f)
                lineTo(511f, 277f)
                lineTo(511f, 430f)
                close()
                moveTo(814f, 904f)
                lineTo(685f, 775f)
                quadTo(640f, 806f, 587.5f, 823f)
                quadTo(535f, 840f, 477f, 840f)
                quadTo(328f, 840f, 224f, 734.5f)
                quadTo(120f, 629f, 120f, 479f)
                lineTo(180f, 479f)
                quadTo(180f, 604f, 266f, 692f)
                quadTo(352f, 780f, 477f, 780f)
                quadTo(523f, 780f, 564.5f, 767f)
                quadTo(606f, 754f, 641f, 731f)
                lineTo(263f, 353f)
                lineTo(142f, 353f)
                lineTo(142f, 232f)
                lineTo(63f, 153f)
                lineTo(106f, 110f)
                lineTo(857f, 861f)
                lineTo(814f, 904f)
                close()
            }
        }.build()
        return _HistoryOff!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryOff: ImageVector? = null
