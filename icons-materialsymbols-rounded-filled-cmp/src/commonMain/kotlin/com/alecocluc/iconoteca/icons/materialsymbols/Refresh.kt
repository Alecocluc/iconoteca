package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Refresh: ImageVector
    get() {
        if (_Refresh != null) {
            return _Refresh!!
        }
        _Refresh = ImageVector.Builder(
            name = "Refresh",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 800f)
                quadTo(347f, 800f, 253.5f, 706.5f)
                quadTo(160f, 613f, 160f, 480f)
                quadTo(160f, 347f, 253.5f, 253.5f)
                quadTo(347f, 160f, 480f, 160f)
                quadTo(565f, 160f, 629f, 194.5f)
                quadTo(693f, 229f, 740f, 289f)
                lineTo(740f, 190f)
                quadTo(740f, 177f, 748.5f, 168.5f)
                quadTo(757f, 160f, 770f, 160f)
                quadTo(783f, 160f, 791.5f, 168.5f)
                quadTo(800f, 177f, 800f, 190f)
                lineTo(800f, 384f)
                quadTo(800f, 397f, 791.5f, 405.5f)
                quadTo(783f, 414f, 770f, 414f)
                lineTo(576f, 414f)
                quadTo(563f, 414f, 554.5f, 405.5f)
                quadTo(546f, 397f, 546f, 384f)
                quadTo(546f, 371f, 554.5f, 362.5f)
                quadTo(563f, 354f, 576f, 354f)
                lineTo(714f, 354f)
                quadTo(676f, 294f, 617f, 257f)
                quadTo(558f, 220f, 480f, 220f)
                quadTo(371f, 220f, 295.5f, 295.5f)
                quadTo(220f, 371f, 220f, 480f)
                quadTo(220f, 589f, 295.5f, 664.5f)
                quadTo(371f, 740f, 480f, 740f)
                quadTo(555f, 740f, 620f, 700.5f)
                quadTo(685f, 661f, 717f, 594f)
                quadTo(722f, 583f, 733.5f, 577.5f)
                quadTo(745f, 572f, 756f, 577f)
                quadTo(768f, 582f, 772f, 593.5f)
                quadTo(776f, 605f, 771f, 617f)
                quadTo(732f, 701f, 653.5f, 750.5f)
                quadTo(575f, 800f, 480f, 800f)
                close()
            }
        }.build()
        return _Refresh!!
    }

@Suppress("ObjectPropertyName")
private var _Refresh: ImageVector? = null
