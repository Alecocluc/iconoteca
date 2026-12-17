package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Schema: ImageVector
    get() {
        if (_Schema != null) {
            return _Schema!!
        }
        _Schema = ImageVector.Builder(
            name = "Schema",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 920f)
                lineTo(160f, 700f)
                lineTo(260f, 700f)
                lineTo(260f, 590f)
                lineTo(160f, 590f)
                lineTo(160f, 370f)
                lineTo(260f, 370f)
                lineTo(260f, 260f)
                lineTo(160f, 260f)
                lineTo(160f, 40f)
                lineTo(420f, 40f)
                lineTo(420f, 260f)
                lineTo(320f, 260f)
                lineTo(320f, 370f)
                lineTo(420f, 370f)
                lineTo(420f, 450f)
                lineTo(580f, 450f)
                lineTo(580f, 370f)
                lineTo(840f, 370f)
                lineTo(840f, 590f)
                lineTo(580f, 590f)
                lineTo(580f, 510f)
                lineTo(420f, 510f)
                lineTo(420f, 590f)
                lineTo(320f, 590f)
                lineTo(320f, 700f)
                lineTo(420f, 700f)
                lineTo(420f, 920f)
                lineTo(160f, 920f)
                close()
            }
        }.build()
        return _Schema!!
    }

@Suppress("ObjectPropertyName")
private var _Schema: ImageVector? = null
