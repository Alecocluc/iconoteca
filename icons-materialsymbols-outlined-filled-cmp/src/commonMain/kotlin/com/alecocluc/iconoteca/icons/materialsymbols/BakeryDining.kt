package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BakeryDining: ImageVector
    get() {
        if (_BakeryDining != null) {
            return _BakeryDining!!
        }
        _BakeryDining = ImageVector.Builder(
            name = "BakeryDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(829f, 713f)
                lineTo(718f, 673f)
                lineTo(801f, 468f)
                lineTo(886f, 643f)
                quadTo(906f, 683f, 885f, 704.5f)
                quadTo(864f, 726f, 829f, 713f)
                close()
                moveTo(583f, 695f)
                lineTo(645f, 312f)
                quadTo(649f, 289f, 662.5f, 280f)
                quadTo(676f, 271f, 699f, 280f)
                lineTo(765f, 306f)
                quadTo(784f, 314f, 791.5f, 328.5f)
                quadTo(799f, 343f, 790f, 365f)
                lineTo(655f, 695f)
                lineTo(583f, 695f)
                close()
                moveTo(315f, 695f)
                lineTo(180f, 365f)
                quadTo(172f, 345f, 178.5f, 329.5f)
                quadTo(185f, 314f, 205f, 306f)
                lineTo(271f, 280f)
                quadTo(291f, 272f, 305.5f, 279f)
                quadTo(320f, 286f, 325f, 312f)
                lineTo(387f, 695f)
                lineTo(315f, 695f)
                close()
                moveTo(141f, 713f)
                quadTo(106f, 726f, 85f, 704.5f)
                quadTo(64f, 683f, 84f, 643f)
                lineTo(169f, 468f)
                lineTo(252f, 673f)
                lineTo(141f, 713f)
                close()
                moveTo(437f, 695f)
                lineTo(371f, 267f)
                quadTo(366f, 234f, 384f, 217f)
                quadTo(402f, 200f, 435f, 200f)
                lineTo(535f, 200f)
                quadTo(568f, 200f, 586f, 217f)
                quadTo(604f, 234f, 599f, 267f)
                lineTo(533f, 695f)
                lineTo(437f, 695f)
                close()
            }
        }.build()
        return _BakeryDining!!
    }

@Suppress("ObjectPropertyName")
private var _BakeryDining: ImageVector? = null
