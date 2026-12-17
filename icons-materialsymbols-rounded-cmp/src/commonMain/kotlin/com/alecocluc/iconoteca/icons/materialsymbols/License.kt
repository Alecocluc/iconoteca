package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.License: ImageVector
    get() {
        if (_License != null) {
            return _License!!
        }
        _License = ImageVector.Builder(
            name = "License",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(402f, 478f)
                quadTo(370f, 446f, 370f, 400f)
                quadTo(370f, 354f, 402f, 322f)
                quadTo(434f, 290f, 480f, 290f)
                quadTo(526f, 290f, 558f, 322f)
                quadTo(590f, 354f, 590f, 400f)
                quadTo(590f, 446f, 558f, 478f)
                quadTo(526f, 510f, 480f, 510f)
                quadTo(434f, 510f, 402f, 478f)
                close()
                moveTo(480f, 841f)
                lineTo(284f, 907f)
                quadTo(270f, 912f, 257f, 902.5f)
                quadTo(244f, 893f, 244f, 878f)
                lineTo(244f, 616f)
                quadTo(199f, 569f, 179.5f, 513f)
                quadTo(160f, 457f, 160f, 400f)
                quadTo(160f, 264f, 252f, 172f)
                quadTo(344f, 80f, 480f, 80f)
                quadTo(616f, 80f, 708f, 172f)
                quadTo(800f, 264f, 800f, 400f)
                quadTo(800f, 457f, 780.5f, 513f)
                quadTo(761f, 569f, 716f, 616f)
                lineTo(716f, 878f)
                quadTo(716f, 893f, 703f, 902.5f)
                quadTo(690f, 912f, 676f, 907f)
                lineTo(480f, 841f)
                close()
                moveTo(664.5f, 584.5f)
                quadTo(740f, 509f, 740f, 400f)
                quadTo(740f, 291f, 664.5f, 215.5f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215.5f)
                quadTo(220f, 291f, 220f, 400f)
                quadTo(220f, 509f, 295.5f, 584.5f)
                quadTo(371f, 660f, 480f, 660f)
                quadTo(589f, 660f, 664.5f, 584.5f)
                close()
                moveTo(304f, 836f)
                lineTo(480f, 781f)
                lineTo(656f, 836f)
                lineTo(656f, 665f)
                quadTo(616f, 694f, 570f, 707f)
                quadTo(524f, 720f, 480f, 720f)
                quadTo(436f, 720f, 390f, 707f)
                quadTo(344f, 694f, 304f, 665f)
                lineTo(304f, 836f)
                close()
                moveTo(480f, 750f)
                close()
            }
        }.build()
        return _License!!
    }

@Suppress("ObjectPropertyName")
private var _License: ImageVector? = null
