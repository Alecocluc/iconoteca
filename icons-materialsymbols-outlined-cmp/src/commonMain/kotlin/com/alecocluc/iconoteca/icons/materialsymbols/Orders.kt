package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Orders: ImageVector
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
                moveTo(164f, 800f)
                lineTo(164f, 283f)
                lineTo(82f, 107f)
                lineTo(138f, 80f)
                lineTo(228f, 283f)
                lineTo(733f, 283f)
                lineTo(823f, 80f)
                lineTo(879f, 107f)
                lineTo(797f, 283f)
                lineTo(797f, 800f)
                lineTo(164f, 800f)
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
