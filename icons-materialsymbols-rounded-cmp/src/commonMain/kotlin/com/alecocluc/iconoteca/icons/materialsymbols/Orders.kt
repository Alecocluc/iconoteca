package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Orders: ImageVector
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
                quadTo(815.34f, 97.33f, 827.17f, 92.67f)
                quadTo(839f, 88f, 851f, 94f)
                quadTo(862f, 99f, 866.5f, 111.5f)
                quadTo(871f, 124f, 866f, 135f)
                lineTo(797f, 283f)
                lineTo(797f, 740f)
                quadTo(797f, 764.75f, 779.38f, 782.37f)
                quadTo(761.75f, 800f, 737f, 800f)
                lineTo(224f, 800f)
                quadTo(199.25f, 800f, 181.63f, 782.37f)
                quadTo(164f, 764.75f, 164f, 740f)
                close()
                moveTo(396f, 503f)
                lineTo(566f, 503f)
                quadTo(578.75f, 503f, 587.38f, 494.32f)
                quadTo(596f, 485.65f, 596f, 472.82f)
                quadTo(596f, 460f, 587.38f, 451.5f)
                quadTo(578.75f, 443f, 566f, 443f)
                lineTo(396f, 443f)
                quadTo(383.25f, 443f, 374.63f, 451.68f)
                quadTo(366f, 460.35f, 366f, 473.18f)
                quadTo(366f, 486f, 374.63f, 494.5f)
                quadTo(383.25f, 503f, 396f, 503f)
                close()
                moveTo(224f, 740f)
                lineTo(737f, 740f)
                lineTo(737f, 343f)
                lineTo(224f, 343f)
                lineTo(224f, 740f)
                close()
                moveTo(224f, 740f)
                lineTo(224f, 343f)
                lineTo(224f, 740f)
                close()
            }
        }.build()
        return _Orders!!
    }

@Suppress("ObjectPropertyName")
private var _Orders: ImageVector? = null
