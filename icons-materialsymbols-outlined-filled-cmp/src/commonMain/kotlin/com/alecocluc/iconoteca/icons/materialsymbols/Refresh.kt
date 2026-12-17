package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Refresh: ImageVector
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
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 414f)
                lineTo(546f, 414f)
                lineTo(546f, 354f)
                lineTo(714f, 354f)
                quadTo(676f, 294f, 617f, 257f)
                quadTo(558f, 220f, 480f, 220f)
                quadTo(371f, 220f, 295.5f, 295.5f)
                quadTo(220f, 371f, 220f, 480f)
                quadTo(220f, 589f, 295.5f, 664.5f)
                quadTo(371f, 740f, 480f, 740f)
                quadTo(563f, 740f, 632f, 692.5f)
                quadTo(701f, 645f, 728f, 567f)
                lineTo(790f, 567f)
                quadTo(761f, 672f, 675f, 736f)
                quadTo(589f, 800f, 480f, 800f)
                close()
            }
        }.build()
        return _Refresh!!
    }

@Suppress("ObjectPropertyName")
private var _Refresh: ImageVector? = null
