package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LabelImportant: ImageVector
    get() {
        if (_LabelImportant != null) {
            return _LabelImportant!!
        }
        _LabelImportant = ImageVector.Builder(
            name = "LabelImportant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(323f, 480f)
                lineTo(80f, 160f)
                lineTo(637f, 160f)
                lineTo(880f, 480f)
                lineTo(638f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(200f, 740f)
                lineTo(607f, 740f)
                lineTo(805f, 480f)
                lineTo(607f, 220f)
                lineTo(200f, 220f)
                lineTo(398f, 480f)
                lineTo(200f, 740f)
                close()
                moveTo(503f, 480f)
                close()
            }
        }.build()
        return _LabelImportant!!
    }

@Suppress("ObjectPropertyName")
private var _LabelImportant: ImageVector? = null
