package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SendTimeExtension: ImageVector
    get() {
        if (_SendTimeExtension != null) {
            return _SendTimeExtension!!
        }
        _SendTimeExtension = ImageVector.Builder(
            name = "SendTimeExtension",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(536f, 879f)
                lineTo(536f, 731f)
                lineTo(694f, 687f)
                lineTo(536f, 643f)
                lineTo(536f, 495f)
                lineTo(920f, 687f)
                lineTo(536f, 879f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 604f)
                quadTo(164f, 599f, 195.5f, 569.5f)
                quadTo(227f, 540f, 227f, 497f)
                quadTo(227f, 454f, 195.5f, 424.5f)
                quadTo(164f, 395f, 120f, 390f)
                lineTo(120f, 154f)
                lineTo(357f, 154f)
                quadTo(368f, 114f, 396.5f, 87f)
                quadTo(425f, 60f, 465f, 60f)
                quadTo(505f, 60f, 533.5f, 87f)
                quadTo(562f, 114f, 573f, 154f)
                lineTo(806f, 154f)
                lineTo(806f, 563f)
                lineTo(476f, 398f)
                lineTo(476f, 734f)
                quadTo(427f, 729f, 394f, 760.5f)
                quadTo(361f, 792f, 356f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _SendTimeExtension!!
    }

@Suppress("ObjectPropertyName")
private var _SendTimeExtension: ImageVector? = null
