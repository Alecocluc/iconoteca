package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Docs: ImageVector
    get() {
        if (_Docs != null) {
            return _Docs!!
        }
        _Docs = ImageVector.Builder(
            name = "Docs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(499f, 80f)
                lineTo(499f, 339f)
                lineTo(760f, 339f)
                lineTo(760f, 880f)
                lineTo(200f, 880f)
                lineTo(200f, 80f)
                lineTo(499f, 80f)
                close()
                moveTo(559f, 80f)
                lineTo(760f, 279f)
                lineTo(559f, 279f)
                lineTo(559f, 80f)
                close()
                moveTo(350f, 732f)
                lineTo(527f, 732f)
                lineTo(527f, 672f)
                lineTo(350f, 672f)
                lineTo(350f, 732f)
                close()
                moveTo(350f, 592f)
                lineTo(610f, 592f)
                lineTo(610f, 532f)
                lineTo(350f, 532f)
                lineTo(350f, 592f)
                close()
            }
        }.build()
        return _Docs!!
    }

@Suppress("ObjectPropertyName")
private var _Docs: ImageVector? = null
