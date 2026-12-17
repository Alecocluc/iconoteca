package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AndroidWifi4Bar: ImageVector
    get() {
        if (_AndroidWifi4Bar != null) {
            return _AndroidWifi4Bar!!
        }
        _AndroidWifi4Bar = ImageVector.Builder(
            name = "AndroidWifi4Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(292f, 641f)
                lineTo(235f, 584f)
                quadTo(286f, 539f, 349f, 515f)
                quadTo(412f, 491f, 480f, 491f)
                quadTo(549f, 491f, 612f, 515f)
                quadTo(675f, 539f, 726f, 584f)
                lineTo(669f, 641f)
                quadTo(629f, 607f, 580.5f, 589.5f)
                quadTo(532f, 572f, 480f, 572f)
                quadTo(428f, 572f, 379.5f, 589.5f)
                quadTo(331f, 607f, 292f, 641f)
                close()
                moveTo(57f, 406f)
                lineTo(0f, 349f)
                quadTo(98f, 257f, 222f, 208.5f)
                quadTo(346f, 160f, 480f, 160f)
                quadTo(614f, 160f, 738f, 208.5f)
                quadTo(862f, 257f, 960f, 349f)
                lineTo(903f, 406f)
                quadTo(816f, 325f, 707f, 282.5f)
                quadTo(598f, 240f, 480f, 240f)
                quadTo(362f, 240f, 253f, 282.5f)
                quadTo(144f, 325f, 57f, 406f)
                close()
                moveTo(175f, 524f)
                lineTo(118f, 467f)
                quadTo(193f, 398f, 286f, 361.5f)
                quadTo(379f, 325f, 481f, 325f)
                quadTo(582f, 325f, 675f, 361f)
                quadTo(768f, 397f, 843f, 466f)
                lineTo(786f, 523f)
                quadTo(723f, 466f, 644.5f, 436f)
                quadTo(566f, 406f, 481f, 406f)
                quadTo(396f, 406f, 317f, 436.5f)
                quadTo(238f, 467f, 175f, 524f)
                close()
                moveTo(480f, 830f)
                lineTo(610f, 700f)
                quadTo(583f, 679f, 550.5f, 667f)
                quadTo(518f, 655f, 481f, 655f)
                quadTo(444f, 655f, 410.5f, 667f)
                quadTo(377f, 679f, 350f, 700f)
                lineTo(480f, 830f)
                close()
            }
        }.build()
        return _AndroidWifi4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidWifi4Bar: ImageVector? = null
