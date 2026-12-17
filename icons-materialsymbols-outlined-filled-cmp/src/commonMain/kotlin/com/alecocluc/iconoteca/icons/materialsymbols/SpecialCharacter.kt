package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SpecialCharacter: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 740f)
                lineTo(365f, 740f)
                quadTo(263f, 703f, 201.5f, 615.5f)
                quadTo(140f, 528f, 140f, 420f)
                quadTo(140f, 278f, 239f, 179f)
                quadTo(338f, 80f, 480f, 80f)
                quadTo(622f, 80f, 721f, 179f)
                quadTo(820f, 278f, 820f, 420f)
                quadTo(820f, 528f, 758.5f, 615.5f)
                quadTo(697f, 703f, 595f, 740f)
                lineTo(840f, 740f)
                lineTo(840f, 840f)
                lineTo(520f, 840f)
                lineTo(520f, 657f)
                quadTo(608f, 643f, 664f, 575.5f)
                quadTo(720f, 508f, 720f, 420f)
                quadTo(720f, 320f, 650f, 250f)
                quadTo(580f, 180f, 480f, 180f)
                quadTo(380f, 180f, 310f, 250f)
                quadTo(240f, 320f, 240f, 420f)
                quadTo(240f, 508f, 296f, 575.5f)
                quadTo(352f, 643f, 440f, 657f)
                lineTo(440f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _SpecialCharacter!!
    }

@Suppress("ObjectPropertyName")
private var _SpecialCharacter: ImageVector? = null
