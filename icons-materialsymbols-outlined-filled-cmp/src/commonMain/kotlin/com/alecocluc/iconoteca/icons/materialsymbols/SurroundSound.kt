package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SurroundSound: ImageVector
    get() {
        if (_SurroundSound != null) {
            return _SurroundSound!!
        }
        _SurroundSound = ImageVector.Builder(
            name = "SurroundSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(561.5f, 559.5f)
                quadTo(594f, 527f, 594f, 481f)
                quadTo(594f, 435f, 561.5f, 402.5f)
                quadTo(529f, 370f, 483f, 370f)
                quadTo(437f, 370f, 404.5f, 402.5f)
                quadTo(372f, 435f, 372f, 481f)
                quadTo(372f, 527f, 404.5f, 559.5f)
                quadTo(437f, 592f, 483f, 592f)
                quadTo(529f, 592f, 561.5f, 559.5f)
                close()
                moveTo(675f, 673f)
                quadTo(713f, 635f, 733.5f, 585f)
                quadTo(754f, 535f, 754f, 481f)
                quadTo(754f, 427f, 733.5f, 377f)
                quadTo(713f, 327f, 675f, 289f)
                lineTo(632f, 332f)
                quadTo(661f, 363f, 677.5f, 401f)
                quadTo(694f, 439f, 694f, 481f)
                quadTo(694f, 523f, 677.5f, 561f)
                quadTo(661f, 599f, 632f, 630f)
                lineTo(675f, 673f)
                close()
                moveTo(291f, 673f)
                lineTo(334f, 630f)
                quadTo(305f, 599f, 288.5f, 561f)
                quadTo(272f, 523f, 272f, 481f)
                quadTo(272f, 439f, 288.5f, 401f)
                quadTo(305f, 363f, 334f, 332f)
                lineTo(291f, 289f)
                quadTo(253f, 327f, 232.5f, 377f)
                quadTo(212f, 427f, 212f, 481f)
                quadTo(212f, 535f, 232.5f, 585f)
                quadTo(253f, 635f, 291f, 673f)
                close()
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _SurroundSound!!
    }

@Suppress("ObjectPropertyName")
private var _SurroundSound: ImageVector? = null
