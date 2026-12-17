package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Barcode: ImageVector
    get() {
        if (_Barcode != null) {
            return _Barcode!!
        }
        _Barcode = ImageVector.Builder(
            name = "Barcode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 760f)
                lineTo(40f, 200f)
                lineTo(125f, 200f)
                lineTo(125f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 200f)
                lineTo(240f, 200f)
                lineTo(240f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(280f, 760f)
                lineTo(280f, 200f)
                lineTo(320f, 200f)
                lineTo(320f, 760f)
                lineTo(280f, 760f)
                close()
                moveTo(400f, 760f)
                lineTo(400f, 200f)
                lineTo(480f, 200f)
                lineTo(480f, 760f)
                lineTo(400f, 760f)
                close()
                moveTo(520f, 760f)
                lineTo(520f, 200f)
                lineTo(640f, 200f)
                lineTo(640f, 760f)
                lineTo(520f, 760f)
                close()
                moveTo(680f, 760f)
                lineTo(680f, 200f)
                lineTo(720f, 200f)
                lineTo(720f, 760f)
                lineTo(680f, 760f)
                close()
                moveTo(800f, 760f)
                lineTo(800f, 200f)
                lineTo(920f, 200f)
                lineTo(920f, 760f)
                lineTo(800f, 760f)
                close()
            }
        }.build()
        return _Barcode!!
    }

@Suppress("ObjectPropertyName")
private var _Barcode: ImageVector? = null
