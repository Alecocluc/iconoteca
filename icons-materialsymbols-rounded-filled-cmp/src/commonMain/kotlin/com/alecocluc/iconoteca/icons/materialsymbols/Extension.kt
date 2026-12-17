package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Extension: ImageVector
    get() {
        if (_Extension != null) {
            return _Extension!!
        }
        _Extension = ImageVector.Builder(
            name = "Extension",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(191f, 840f)
                quadTo(162f, 840f, 141f, 819f)
                quadTo(120f, 798f, 120f, 768f)
                lineTo(120f, 647f)
                quadTo(120f, 639f, 125f, 634f)
                quadTo(130f, 629f, 138f, 627f)
                quadTo(183f, 618f, 213.5f, 584f)
                quadTo(244f, 550f, 244f, 502f)
                quadTo(244f, 454f, 214f, 419.5f)
                quadTo(184f, 385f, 139f, 377f)
                quadTo(131f, 375f, 126f, 370f)
                quadTo(121f, 365f, 121f, 357f)
                lineTo(121f, 231f)
                quadTo(121f, 201f, 141.5f, 180.5f)
                quadTo(162f, 160f, 192f, 160f)
                lineTo(328f, 160f)
                quadTo(335f, 111f, 372f, 78f)
                quadTo(409f, 45f, 459f, 45f)
                quadTo(508f, 45f, 545f, 78f)
                quadTo(582f, 111f, 590f, 160f)
                lineTo(729f, 160f)
                quadTo(759f, 160f, 779.5f, 180.5f)
                quadTo(800f, 201f, 800f, 231f)
                lineTo(800f, 378f)
                quadTo(838f, 396f, 860.5f, 427.5f)
                quadTo(883f, 459f, 883f, 502f)
                quadTo(883f, 545f, 860.5f, 577f)
                quadTo(838f, 609f, 800f, 626f)
                lineTo(800f, 768f)
                quadTo(800f, 798f, 779.5f, 819f)
                quadTo(759f, 840f, 729f, 840f)
                lineTo(191f, 840f)
                close()
            }
        }.build()
        return _Extension!!
    }

@Suppress("ObjectPropertyName")
private var _Extension: ImageVector? = null
