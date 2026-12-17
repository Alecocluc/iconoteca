package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.JumpToElement: ImageVector
    get() {
        if (_JumpToElement != null) {
            return _JumpToElement!!
        }
        _JumpToElement = ImageVector.Builder(
            name = "JumpToElement",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 520f)
                lineTo(440f, 380f)
                lineTo(500f, 380f)
                lineTo(500f, 460f)
                lineTo(580f, 460f)
                lineTo(580f, 520f)
                lineTo(440f, 520f)
                close()
                moveTo(740f, 520f)
                lineTo(740f, 460f)
                lineTo(820f, 460f)
                lineTo(820f, 380f)
                lineTo(880f, 380f)
                lineTo(880f, 520f)
                lineTo(740f, 520f)
                close()
                moveTo(440f, 220f)
                lineTo(440f, 80f)
                lineTo(580f, 80f)
                lineTo(580f, 140f)
                lineTo(500f, 140f)
                lineTo(500f, 220f)
                lineTo(440f, 220f)
                close()
                moveTo(820f, 220f)
                lineTo(820f, 140f)
                lineTo(740f, 140f)
                lineTo(740f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 220f)
                lineTo(820f, 220f)
                close()
                moveTo(122f, 880f)
                lineTo(80f, 838f)
                lineTo(338f, 580f)
                lineTo(120f, 580f)
                lineTo(120f, 520f)
                lineTo(440f, 520f)
                lineTo(440f, 840f)
                lineTo(380f, 840f)
                lineTo(380f, 622f)
                lineTo(122f, 880f)
                close()
            }
        }.build()
        return _JumpToElement!!
    }

@Suppress("ObjectPropertyName")
private var _JumpToElement: ImageVector? = null
