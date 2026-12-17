package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MenuOpen: ImageVector
    get() {
        if (_MenuOpen != null) {
            return _MenuOpen!!
        }
        _MenuOpen = ImageVector.Builder(
            name = "MenuOpen",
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
                lineTo(640f, 660f)
                lineTo(640f, 720f)
                lineTo(120f, 720f)
                close()
                moveTo(798f, 668f)
                lineTo(609f, 479f)
                lineTo(797f, 291f)
                lineTo(840f, 334f)
                lineTo(695f, 479f)
                lineTo(841f, 625f)
                lineTo(798f, 668f)
                close()
                moveTo(120f, 508f)
                lineTo(120f, 448f)
                lineTo(520f, 448f)
                lineTo(520f, 508f)
                lineTo(120f, 508f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(640f, 240f)
                lineTo(640f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _MenuOpen!!
    }

@Suppress("ObjectPropertyName")
private var _MenuOpen: ImageVector? = null
