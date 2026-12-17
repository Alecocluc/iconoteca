package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatImageInlineLeft: ImageVector
    get() {
        if (_FormatImageInlineLeft != null) {
            return _FormatImageInlineLeft!!
        }
        _FormatImageInlineLeft = ImageVector.Builder(
            name = "FormatImageInlineLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 285f)
                lineTo(510f, 285f)
                lineTo(510f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(180f, 615f)
                lineTo(450f, 615f)
                lineTo(450f, 345f)
                lineTo(180f, 345f)
                lineTo(180f, 615f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(315f, 480f)
                close()
                moveTo(570f, 675f)
                lineTo(570f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(570f, 675f)
                close()
            }
        }.build()
        return _FormatImageInlineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _FormatImageInlineLeft: ImageVector? = null
