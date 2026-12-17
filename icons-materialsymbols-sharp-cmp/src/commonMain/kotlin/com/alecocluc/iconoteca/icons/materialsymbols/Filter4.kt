package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Filter4: ImageVector
    get() {
        if (_Filter4 != null) {
            return _Filter4!!
        }
        _Filter4 = ImageVector.Builder(
            name = "Filter4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(260f, 700f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(573f, 622f)
                lineTo(633f, 622f)
                lineTo(633f, 217f)
                lineTo(573f, 217f)
                lineTo(573f, 365f)
                lineTo(463f, 365f)
                lineTo(463f, 217f)
                lineTo(403f, 217f)
                lineTo(403f, 425f)
                lineTo(573f, 425f)
                lineTo(573f, 622f)
                close()
            }
        }.build()
        return _Filter4!!
    }

@Suppress("ObjectPropertyName")
private var _Filter4: ImageVector? = null
