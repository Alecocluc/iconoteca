package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RainyHeavy: ImageVector
    get() {
        if (_RainyHeavy != null) {
            return _RainyHeavy!!
        }
        _RainyHeavy = ImageVector.Builder(
            name = "RainyHeavy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(307f, 760f)
                lineTo(40f, 227f)
                lineTo(93f, 200f)
                lineTo(360f, 733f)
                lineTo(307f, 760f)
                close()
                moveTo(493f, 761f)
                lineTo(226f, 227f)
                lineTo(280f, 200f)
                lineTo(547f, 733f)
                lineTo(493f, 761f)
                close()
                moveTo(680f, 760f)
                lineTo(413f, 226f)
                lineTo(467f, 200f)
                lineTo(734f, 732f)
                lineTo(680f, 760f)
                close()
                moveTo(867f, 760f)
                lineTo(600f, 226f)
                lineTo(654f, 200f)
                lineTo(920f, 733f)
                lineTo(867f, 760f)
                close()
            }
        }.build()
        return _RainyHeavy!!
    }

@Suppress("ObjectPropertyName")
private var _RainyHeavy: ImageVector? = null
