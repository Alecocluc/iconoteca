package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Artist: ImageVector
    get() {
        if (_Artist != null) {
            return _Artist!!
        }
        _Artist = ImageVector.Builder(
            name = "Artist",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(616f, 771f)
                quadTo(587f, 742f, 587f, 695f)
                quadTo(587f, 648f, 616f, 619f)
                quadTo(645f, 590f, 692f, 590f)
                quadTo(709f, 590f, 723f, 594f)
                quadTo(737f, 598f, 748f, 606f)
                lineTo(748f, 430f)
                quadTo(748f, 417f, 756.5f, 408.5f)
                quadTo(765f, 400f, 778f, 400f)
                lineTo(850f, 400f)
                quadTo(863f, 400f, 871.5f, 408.5f)
                quadTo(880f, 417f, 880f, 430f)
                quadTo(880f, 443f, 871.5f, 451.5f)
                quadTo(863f, 460f, 850f, 460f)
                lineTo(797f, 460f)
                lineTo(797f, 695f)
                quadTo(797f, 742f, 768f, 771f)
                quadTo(739f, 800f, 692f, 800f)
                quadTo(645f, 800f, 616f, 771f)
                close()
                moveTo(292f, 437f)
                quadTo(250f, 395f, 250f, 329f)
                quadTo(250f, 263f, 292f, 221f)
                quadTo(334f, 179f, 400f, 179f)
                quadTo(466f, 179f, 508f, 221f)
                quadTo(550f, 263f, 550f, 329f)
                quadTo(550f, 395f, 508f, 437f)
                quadTo(466f, 479f, 400f, 479f)
                quadTo(334f, 479f, 292f, 437f)
                close()
                moveTo(110f, 800f)
                quadTo(97f, 800f, 88.5f, 791.5f)
                quadTo(80f, 783f, 80f, 770f)
                lineTo(80f, 706f)
                quadTo(80f, 674f, 97f, 644.5f)
                quadTo(114f, 615f, 148f, 600f)
                quadTo(223f, 567f, 281.5f, 553.5f)
                quadTo(340f, 540f, 400f, 540f)
                quadTo(437f, 540f, 472f, 544.5f)
                quadTo(507f, 549f, 543f, 560f)
                quadTo(556f, 564f, 559.5f, 577f)
                quadTo(563f, 590f, 554f, 601f)
                quadTo(537f, 624f, 528.5f, 649.5f)
                quadTo(520f, 675f, 520f, 701f)
                quadTo(520f, 717f, 523f, 733.5f)
                quadTo(526f, 750f, 534f, 764f)
                quadTo(540f, 777f, 534f, 788.5f)
                quadTo(528f, 800f, 515f, 800f)
                lineTo(110f, 800f)
                close()
            }
        }.build()
        return _Artist!!
    }

@Suppress("ObjectPropertyName")
private var _Artist: ImageVector? = null
