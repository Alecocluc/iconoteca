package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Grid4x4: ImageVector
    get() {
        if (_Grid4x4 != null) {
            return _Grid4x4!!
        }
        _Grid4x4 = ImageVector.Builder(
            name = "Grid4x4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215f, 880f)
                lineTo(215f, 745f)
                lineTo(80f, 745f)
                lineTo(80f, 685f)
                lineTo(215f, 685f)
                lineTo(215f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(215f, 450f)
                lineTo(215f, 275f)
                lineTo(80f, 275f)
                lineTo(80f, 215f)
                lineTo(215f, 215f)
                lineTo(215f, 80f)
                lineTo(275f, 80f)
                lineTo(275f, 215f)
                lineTo(450f, 215f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 215f)
                lineTo(685f, 215f)
                lineTo(685f, 80f)
                lineTo(745f, 80f)
                lineTo(745f, 215f)
                lineTo(880f, 215f)
                lineTo(880f, 275f)
                lineTo(745f, 275f)
                lineTo(745f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(745f, 510f)
                lineTo(745f, 685f)
                lineTo(880f, 685f)
                lineTo(880f, 745f)
                lineTo(745f, 745f)
                lineTo(745f, 880f)
                lineTo(685f, 880f)
                lineTo(685f, 745f)
                lineTo(510f, 745f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                lineTo(450f, 745f)
                lineTo(275f, 745f)
                lineTo(275f, 880f)
                lineTo(215f, 880f)
                close()
                moveTo(275f, 685f)
                lineTo(450f, 685f)
                lineTo(450f, 510f)
                lineTo(275f, 510f)
                lineTo(275f, 685f)
                close()
                moveTo(510f, 685f)
                lineTo(685f, 685f)
                lineTo(685f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 685f)
                close()
                moveTo(275f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 275f)
                lineTo(275f, 275f)
                lineTo(275f, 450f)
                close()
                moveTo(510f, 450f)
                lineTo(685f, 450f)
                lineTo(685f, 275f)
                lineTo(510f, 275f)
                lineTo(510f, 450f)
                close()
            }
        }.build()
        return _Grid4x4!!
    }

@Suppress("ObjectPropertyName")
private var _Grid4x4: ImageVector? = null
