package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ListArrow: ImageVector
    get() {
        if (_ListArrow != null) {
            return _ListArrow!!
        }
        _ListArrow = ImageVector.Builder(
            name = "ListArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 798f)
                lineTo(80f, 647f)
                lineTo(122f, 606f)
                lineTo(200f, 682f)
                lineTo(200f, 199f)
                lineTo(260f, 199f)
                lineTo(260f, 682f)
                lineTo(337f, 606f)
                lineTo(379f, 647f)
                lineTo(230f, 798f)
                close()
                moveTo(489f, 761f)
                lineTo(489f, 701f)
                lineTo(880f, 701f)
                lineTo(880f, 761f)
                lineTo(489f, 761f)
                close()
                moveTo(489f, 510f)
                lineTo(489f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(489f, 510f)
                close()
                moveTo(489f, 259f)
                lineTo(489f, 199f)
                lineTo(880f, 199f)
                lineTo(880f, 259f)
                lineTo(489f, 259f)
                close()
            }
        }.build()
        return _ListArrow!!
    }

@Suppress("ObjectPropertyName")
private var _ListArrow: ImageVector? = null
