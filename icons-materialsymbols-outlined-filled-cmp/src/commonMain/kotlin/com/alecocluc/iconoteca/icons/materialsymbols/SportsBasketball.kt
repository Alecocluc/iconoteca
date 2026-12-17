package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsBasketball: ImageVector
    get() {
        if (_SportsBasketball != null) {
            return _SportsBasketball!!
        }
        _SportsBasketball = ImageVector.Builder(
            name = "SportsBasketball",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81f, 450f)
                quadTo(83f, 403f, 104f, 345f)
                quadTo(125f, 287f, 156f, 244f)
                quadTo(219f, 298f, 245f, 350f)
                quadTo(271f, 402f, 278f, 450f)
                lineTo(81f, 450f)
                close()
                moveTo(682f, 450f)
                quadTo(689f, 402f, 715f, 350f)
                quadTo(741f, 298f, 804f, 244f)
                quadTo(835f, 287f, 856f, 345f)
                quadTo(877f, 403f, 879f, 450f)
                lineTo(682f, 450f)
                close()
                moveTo(156f, 715f)
                quadTo(125f, 672f, 104f, 614.5f)
                quadTo(83f, 557f, 81f, 510f)
                lineTo(278f, 510f)
                quadTo(271f, 558f, 245f, 609.5f)
                quadTo(219f, 661f, 156f, 715f)
                close()
                moveTo(804f, 715f)
                quadTo(741f, 661f, 715f, 609.5f)
                quadTo(689f, 558f, 682f, 510f)
                lineTo(879f, 510f)
                quadTo(877f, 557f, 856f, 614.5f)
                quadTo(835f, 672f, 804f, 715f)
                close()
                moveTo(339f, 450f)
                quadTo(331f, 389f, 302f, 328.5f)
                quadTo(273f, 268f, 196f, 198f)
                quadTo(239f, 156f, 302f, 122f)
                quadTo(365f, 88f, 450f, 81f)
                lineTo(450f, 450f)
                lineTo(339f, 450f)
                close()
                moveTo(510f, 450f)
                lineTo(510f, 81f)
                quadTo(595f, 88f, 658.5f, 122f)
                quadTo(722f, 156f, 765f, 198f)
                quadTo(688f, 268f, 658.5f, 328.5f)
                quadTo(629f, 389f, 621f, 450f)
                lineTo(510f, 450f)
                close()
                moveTo(450f, 879f)
                quadTo(360f, 872f, 299.5f, 837.5f)
                quadTo(239f, 803f, 196f, 761f)
                quadTo(273f, 691f, 302f, 631f)
                quadTo(331f, 571f, 339f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 879f)
                close()
                moveTo(510f, 879f)
                lineTo(510f, 510f)
                lineTo(621f, 510f)
                quadTo(629f, 571f, 658.5f, 631f)
                quadTo(688f, 691f, 765f, 761f)
                quadTo(722f, 803f, 661f, 837.5f)
                quadTo(600f, 872f, 510f, 879f)
                close()
            }
        }.build()
        return _SportsBasketball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsBasketball: ImageVector? = null
