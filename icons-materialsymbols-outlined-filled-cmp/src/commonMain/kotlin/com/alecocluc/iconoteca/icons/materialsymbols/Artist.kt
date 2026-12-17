package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Artist: ImageVector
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
                lineTo(748f, 400f)
                lineTo(880f, 400f)
                lineTo(880f, 460f)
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
                moveTo(80f, 800f)
                lineTo(80f, 706f)
                quadTo(80f, 674f, 97f, 644.5f)
                quadTo(114f, 615f, 148f, 600f)
                quadTo(223f, 567f, 281.5f, 553.5f)
                quadTo(340f, 540f, 400f, 540f)
                quadTo(447f, 540f, 490.5f, 547.5f)
                quadTo(534f, 555f, 581f, 572f)
                quadTo(528f, 618f, 520f, 685f)
                quadTo(512f, 752f, 560f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _Artist!!
    }

@Suppress("ObjectPropertyName")
private var _Artist: ImageVector? = null
