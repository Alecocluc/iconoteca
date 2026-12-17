package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SpecialCharacter: ImageVector
    get() {
        if (_SpecialCharacter != null) {
            return _SpecialCharacter!!
        }
        _SpecialCharacter = ImageVector.Builder(
            name = "SpecialCharacter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 250f)
                quadTo(240f, 320f, 240f, 420f)
                quadTo(240f, 495f, 281.5f, 556f)
                quadTo(323f, 617f, 392f, 644f)
                quadTo(412f, 652f, 426f, 668.5f)
                quadTo(440f, 685f, 440f, 707f)
                lineTo(440f, 795f)
                quadTo(440f, 814f, 427f, 827f)
                quadTo(414f, 840f, 395f, 840f)
                lineTo(170f, 840f)
                quadTo(149f, 840f, 134.5f, 825.5f)
                quadTo(120f, 811f, 120f, 790f)
                quadTo(120f, 769f, 134.5f, 754.5f)
                quadTo(149f, 740f, 170f, 740f)
                lineTo(365f, 740f)
                quadTo(263f, 703f, 201.5f, 615.5f)
                quadTo(140f, 528f, 140f, 420f)
                quadTo(140f, 278f, 239f, 179f)
                quadTo(338f, 80f, 480f, 80f)
                quadTo(622f, 80f, 721f, 179f)
                quadTo(820f, 278f, 820f, 420f)
                quadTo(820f, 528f, 758.5f, 615.5f)
                quadTo(697f, 703f, 595f, 740f)
                lineTo(790f, 740f)
                quadTo(811f, 740f, 825.5f, 754.5f)
                quadTo(840f, 769f, 840f, 790f)
                quadTo(840f, 811f, 825.5f, 825.5f)
                quadTo(811f, 840f, 790f, 840f)
                lineTo(565f, 840f)
                quadTo(546f, 840f, 533f, 827f)
                quadTo(520f, 814f, 520f, 795f)
                lineTo(520f, 707f)
                quadTo(520f, 685f, 534f, 668.5f)
                quadTo(548f, 652f, 568f, 644f)
                quadTo(637f, 617f, 678.5f, 556f)
                quadTo(720f, 495f, 720f, 420f)
                quadTo(720f, 320f, 650f, 250f)
                quadTo(580f, 180f, 480f, 180f)
                quadTo(380f, 180f, 310f, 250f)
                close()
            }
        }.build()
        return _SpecialCharacter!!
    }

@Suppress("ObjectPropertyName")
private var _SpecialCharacter: ImageVector? = null
