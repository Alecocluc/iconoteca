package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HomeStorageGear: ImageVector
    get() {
        if (_HomeStorageGear != null) {
            return _HomeStorageGear!!
        }
        _HomeStorageGear = ImageVector.Builder(
            name = "HomeStorageGear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 300f)
                lineTo(210f, 240f)
                lineTo(750f, 240f)
                lineTo(750f, 300f)
                lineTo(210f, 300f)
                close()
                moveTo(290f, 180f)
                lineTo(290f, 120f)
                lineTo(670f, 120f)
                lineTo(670f, 180f)
                lineTo(290f, 180f)
                close()
                moveTo(696f, 898f)
                lineTo(691f, 850f)
                quadTo(670f, 844f, 651f, 833f)
                quadTo(632f, 822f, 616f, 807f)
                lineTo(574f, 827f)
                lineTo(539f, 773f)
                lineTo(577f, 743f)
                quadTo(571f, 723f, 571f, 701.5f)
                quadTo(571f, 680f, 577f, 660f)
                lineTo(539f, 630f)
                lineTo(574f, 575f)
                lineTo(616f, 595f)
                quadTo(633f, 581f, 651.5f, 570f)
                quadTo(670f, 559f, 691f, 553f)
                lineTo(696f, 504f)
                lineTo(756f, 504f)
                lineTo(762f, 553f)
                quadTo(783f, 559f, 801.5f, 570f)
                quadTo(820f, 581f, 837f, 595f)
                lineTo(879f, 575f)
                lineTo(914f, 630f)
                lineTo(876f, 660f)
                quadTo(882f, 680f, 882f, 701.5f)
                quadTo(882f, 723f, 876f, 743f)
                lineTo(914f, 773f)
                lineTo(879f, 827f)
                lineTo(837f, 807f)
                quadTo(821f, 822f, 802f, 833f)
                quadTo(783f, 844f, 762f, 850f)
                lineTo(756f, 898f)
                lineTo(696f, 898f)
                close()
                moveTo(798f, 773f)
                quadTo(828f, 743f, 828f, 701f)
                quadTo(828f, 659f, 798f, 629f)
                quadTo(768f, 599f, 726f, 599f)
                quadTo(684f, 599f, 654f, 629f)
                quadTo(624f, 659f, 624f, 701f)
                quadTo(624f, 743f, 654f, 773f)
                quadTo(684f, 803f, 726f, 803f)
                quadTo(768f, 803f, 798f, 773f)
                close()
                moveTo(483f, 840f)
                lineTo(200f, 840f)
                lineTo(120f, 360f)
                lineTo(840f, 360f)
                lineTo(826f, 439f)
                quadTo(800f, 429f, 777.5f, 424.5f)
                quadTo(755f, 420f, 726f, 420f)
                quadTo(609f, 420f, 527.5f, 502f)
                quadTo(446f, 584f, 446f, 701f)
                quadTo(446f, 737f, 456f, 772.5f)
                quadTo(466f, 808f, 483f, 840f)
                close()
            }
        }.build()
        return _HomeStorageGear!!
    }

@Suppress("ObjectPropertyName")
private var _HomeStorageGear: ImageVector? = null
