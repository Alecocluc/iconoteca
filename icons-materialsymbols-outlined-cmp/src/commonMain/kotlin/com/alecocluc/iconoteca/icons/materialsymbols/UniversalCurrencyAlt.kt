package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.UniversalCurrencyAlt: ImageVector
    get() {
        if (_UniversalCurrencyAlt != null) {
            return _UniversalCurrencyAlt!!
        }
        _UniversalCurrencyAlt = ImageVector.Builder(
            name = "UniversalCurrencyAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(610f, 650f)
                lineTo(770f, 650f)
                lineTo(770f, 490f)
                lineTo(720f, 490f)
                lineTo(720f, 600f)
                lineTo(610f, 600f)
                lineTo(610f, 650f)
                close()
                moveTo(480.06f, 595f)
                quadTo(528f, 595f, 561.5f, 561.44f)
                quadTo(595f, 527.88f, 595f, 479.94f)
                quadTo(595f, 432f, 561.44f, 398.5f)
                quadTo(527.88f, 365f, 479.94f, 365f)
                quadTo(432f, 365f, 398.5f, 398.56f)
                quadTo(365f, 432.12f, 365f, 480.06f)
                quadTo(365f, 528f, 398.56f, 561.5f)
                quadTo(432.12f, 595f, 480.06f, 595f)
                close()
                moveTo(190f, 475f)
                lineTo(240f, 475f)
                lineTo(240f, 365f)
                lineTo(350f, 365f)
                lineTo(350f, 315f)
                lineTo(190f, 315f)
                lineTo(190f, 475f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _UniversalCurrencyAlt!!
    }

@Suppress("ObjectPropertyName")
private var _UniversalCurrencyAlt: ImageVector? = null
