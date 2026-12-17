package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Toll: ImageVector
    get() {
        if (_Toll != null) {
            return _Toll!!
        }
        _Toll = ImageVector.Builder(
            name = "Toll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373f, 707f)
                quadTo(280f, 614f, 280f, 480f)
                quadTo(280f, 346f, 373f, 253f)
                quadTo(466f, 160f, 600f, 160f)
                quadTo(734f, 160f, 827f, 253f)
                quadTo(920f, 346f, 920f, 480f)
                quadTo(920f, 614f, 827f, 707f)
                quadTo(734f, 800f, 600f, 800f)
                quadTo(466f, 800f, 373f, 707f)
                close()
                moveTo(294f, 788f)
                quadTo(181f, 774f, 110.5f, 684.5f)
                quadTo(40f, 595f, 40f, 480f)
                quadTo(40f, 365f, 110.5f, 275.5f)
                quadTo(181f, 186f, 294f, 172f)
                lineTo(294f, 230f)
                quadTo(206f, 246f, 153f, 317.5f)
                quadTo(100f, 389f, 100f, 480f)
                quadTo(100f, 571f, 153f, 642.5f)
                quadTo(206f, 714f, 294f, 730f)
                lineTo(294f, 788f)
                close()
                moveTo(600f, 480f)
                close()
                moveTo(783.5f, 663.5f)
                quadTo(860f, 587f, 860f, 480f)
                quadTo(860f, 373f, 783.5f, 296.5f)
                quadTo(707f, 220f, 600f, 220f)
                quadTo(493f, 220f, 416.5f, 296.5f)
                quadTo(340f, 373f, 340f, 480f)
                quadTo(340f, 587f, 416.5f, 663.5f)
                quadTo(493f, 740f, 600f, 740f)
                quadTo(707f, 740f, 783.5f, 663.5f)
                close()
            }
        }.build()
        return _Toll!!
    }

@Suppress("ObjectPropertyName")
private var _Toll: ImageVector? = null
