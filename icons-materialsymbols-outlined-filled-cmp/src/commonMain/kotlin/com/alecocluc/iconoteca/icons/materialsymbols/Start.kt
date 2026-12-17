package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Start: ImageVector
    get() {
        if (_Start != null) {
            return _Start!!
        }
        _Start = ImageVector.Builder(
            name = "Start",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(140f, 240f)
                lineTo(140f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(639f, 721f)
                lineTo(596f, 679f)
                lineTo(765f, 510f)
                lineTo(239f, 510f)
                lineTo(239f, 450f)
                lineTo(765f, 450f)
                lineTo(597f, 281f)
                lineTo(639f, 239f)
                lineTo(880f, 480f)
                lineTo(639f, 721f)
                close()
            }
        }.build()
        return _Start!!
    }

@Suppress("ObjectPropertyName")
private var _Start: ImageVector? = null
