package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatQuote: ImageVector
    get() {
        if (_FormatQuote != null) {
            return _FormatQuote!!
        }
        _FormatQuote = ImageVector.Builder(
            name = "FormatQuote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 720f)
                lineTo(342f, 558f)
                quadTo(337f, 559f, 331f, 559.5f)
                quadTo(325f, 560f, 320f, 560f)
                quadTo(254f, 560f, 207f, 513f)
                quadTo(160f, 466f, 160f, 400f)
                quadTo(160f, 334f, 207f, 287f)
                quadTo(254f, 240f, 320f, 240f)
                quadTo(386f, 240f, 433f, 287f)
                quadTo(480f, 334f, 480f, 400f)
                quadTo(480f, 421f, 474.5f, 441f)
                quadTo(469f, 461f, 458f, 480f)
                lineTo(320f, 720f)
                lineTo(248f, 720f)
                close()
                moveTo(608f, 720f)
                lineTo(702f, 558f)
                quadTo(697f, 559f, 691f, 559.5f)
                quadTo(685f, 560f, 680f, 560f)
                quadTo(614f, 560f, 567f, 513f)
                quadTo(520f, 466f, 520f, 400f)
                quadTo(520f, 334f, 567f, 287f)
                quadTo(614f, 240f, 680f, 240f)
                quadTo(746f, 240f, 793f, 287f)
                quadTo(840f, 334f, 840f, 400f)
                quadTo(840f, 421f, 834.5f, 441f)
                quadTo(829f, 461f, 818f, 480f)
                lineTo(680f, 720f)
                lineTo(608f, 720f)
                close()
            }
        }.build()
        return _FormatQuote!!
    }

@Suppress("ObjectPropertyName")
private var _FormatQuote: ImageVector? = null
