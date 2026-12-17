package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatImageInlineRight: ImageVector
    get() {
        if (_FormatImageInlineRight != null) {
            return _FormatImageInlineRight!!
        }
        _FormatImageInlineRight = ImageVector.Builder(
            name = "FormatImageInlineRight",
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
                moveTo(450f, 675f)
                lineTo(450f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 675f)
                lineTo(450f, 675f)
                close()
                moveTo(510f, 615f)
                lineTo(780f, 615f)
                lineTo(780f, 345f)
                lineTo(510f, 345f)
                lineTo(510f, 615f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(390f, 615f)
                lineTo(390f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(645f, 480f)
                close()
            }
        }.build()
        return _FormatImageInlineRight!!
    }

@Suppress("ObjectPropertyName")
private var _FormatImageInlineRight: ImageVector? = null
