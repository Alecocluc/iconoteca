package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Orders: ImageVector
    get() {
        if (_Orders != null) {
            return _Orders!!
        }
        _Orders = ImageVector.Builder(
            name = "Orders",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 740f)
                lineTo(164f, 283f)
                lineTo(95f, 134f)
                quadTo(90f, 123f, 94f, 111f)
                quadTo(98f, 99f, 109f, 94f)
                quadTo(121f, 88f, 133.5f, 92.5f)
                quadTo(146f, 97f, 151f, 109f)
                lineTo(228f, 283f)
                lineTo(733f, 283f)
                lineTo(810f, 109f)
                quadTo(815f, 97f, 827f, 92.5f)
                quadTo(839f, 88f, 851f, 94f)
                quadTo(862f, 99f, 866.5f, 111.5f)
                quadTo(871f, 124f, 866f, 135f)
                lineTo(797f, 283f)
                lineTo(797f, 740f)
                quadTo(797f, 765f, 779.5f, 782.5f)
                quadTo(762f, 800f, 737f, 800f)
                lineTo(224f, 800f)
                quadTo(199f, 800f, 181.5f, 782.5f)
                quadTo(164f, 765f, 164f, 740f)
                close()
                moveTo(396f, 503f)
                lineTo(566f, 503f)
                quadTo(579f, 503f, 587.5f, 494.5f)
                quadTo(596f, 486f, 596f, 473f)
                quadTo(596f, 460f, 587.5f, 451.5f)
                quadTo(579f, 443f, 566f, 443f)
                lineTo(396f, 443f)
                quadTo(383f, 443f, 374.5f, 451.5f)
                quadTo(366f, 460f, 366f, 473f)
                quadTo(366f, 486f, 374.5f, 494.5f)
                quadTo(383f, 503f, 396f, 503f)
                close()
            }
        }.build()
        return _Orders!!
    }

@Suppress("ObjectPropertyName")
private var _Orders: ImageVector? = null
