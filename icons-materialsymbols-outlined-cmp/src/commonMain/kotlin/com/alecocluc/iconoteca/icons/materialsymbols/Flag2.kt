package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Flag2: ImageVector
    get() {
        if (_Flag2 != null) {
            return _Flag2!!
        }
        _Flag2 = ImageVector.Builder(
            name = "Flag2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 880f)
                lineTo(200f, 120f)
                lineTo(840f, 120f)
                lineTo(749f, 314f)
                lineTo(840f, 508f)
                lineTo(260f, 508f)
                lineTo(260f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(260f, 448f)
                lineTo(745f, 448f)
                lineTo(682f, 314f)
                lineTo(745f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 448f)
                close()
                moveTo(260f, 448f)
                lineTo(260f, 180f)
                lineTo(260f, 448f)
                close()
            }
        }.build()
        return _Flag2!!
    }

@Suppress("ObjectPropertyName")
private var _Flag2: ImageVector? = null
