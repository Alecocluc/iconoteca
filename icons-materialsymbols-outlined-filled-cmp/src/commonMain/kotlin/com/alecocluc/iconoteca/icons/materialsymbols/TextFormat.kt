package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextFormat: ImageVector
    get() {
        if (_TextFormat != null) {
            return _TextFormat!!
        }
        _TextFormat = ImageVector.Builder(
            name = "TextFormat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                lineTo(200f, 700f)
                lineTo(760f, 700f)
                lineTo(760f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(276f, 600f)
                lineTo(451f, 160f)
                lineTo(509f, 160f)
                lineTo(684f, 600f)
                lineTo(629f, 600f)
                lineTo(584f, 481f)
                lineTo(376f, 481f)
                lineTo(331f, 600f)
                lineTo(276f, 600f)
                close()
                moveTo(393f, 436f)
                lineTo(567f, 436f)
                lineTo(482f, 214f)
                lineTo(478f, 214f)
                lineTo(393f, 436f)
                close()
            }
        }.build()
        return _TextFormat!!
    }

@Suppress("ObjectPropertyName")
private var _TextFormat: ImageVector? = null
