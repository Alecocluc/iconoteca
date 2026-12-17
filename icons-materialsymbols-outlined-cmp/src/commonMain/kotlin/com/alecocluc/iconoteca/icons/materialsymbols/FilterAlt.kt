package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FilterAlt: ImageVector
    get() {
        if (_FilterAlt != null) {
            return _FilterAlt!!
        }
        _FilterAlt = ImageVector.Builder(
            name = "FilterAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 800f)
                quadTo(423f, 800f, 411.5f, 788.5f)
                quadTo(400f, 777f, 400f, 760f)
                lineTo(400f, 520f)
                lineTo(161f, 215f)
                quadTo(147f, 198f, 157f, 179f)
                quadTo(167f, 160f, 188f, 160f)
                lineTo(772f, 160f)
                quadTo(793f, 160f, 803f, 179f)
                quadTo(813f, 198f, 799f, 215f)
                lineTo(560f, 520f)
                lineTo(560f, 760f)
                quadTo(560f, 777f, 548.5f, 788.5f)
                quadTo(537f, 800f, 520f, 800f)
                lineTo(440f, 800f)
                close()
                moveTo(480f, 524f)
                lineTo(720f, 220f)
                lineTo(240f, 220f)
                lineTo(480f, 524f)
                close()
                moveTo(480f, 524f)
                close()
            }
        }.build()
        return _FilterAlt!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAlt: ImageVector? = null
