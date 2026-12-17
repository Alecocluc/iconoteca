package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Notes: ImageVector
    get() {
        if (_Notes != null) {
            return _Notes!!
        }
        _Notes = ImageVector.Builder(
            name = "Notes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 720f)
                lineTo(120f, 660f)
                lineTo(600f, 660f)
                lineTo(600f, 720f)
                lineTo(120f, 720f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _Notes!!
    }

@Suppress("ObjectPropertyName")
private var _Notes: ImageVector? = null
