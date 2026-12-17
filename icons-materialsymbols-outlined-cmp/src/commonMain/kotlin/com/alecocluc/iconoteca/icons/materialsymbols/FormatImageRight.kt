package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatImageRight: ImageVector
    get() {
        if (_FormatImageRight != null) {
            return _FormatImageRight!!
        }
        _FormatImageRight = ImageVector.Builder(
            name = "FormatImageRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(390f, 615f)
                lineTo(390f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(390f, 450f)
                lineTo(390f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(390f, 285f)
                lineTo(390f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(645f, 480f)
                close()
            }
        }.build()
        return _FormatImageRight!!
    }

@Suppress("ObjectPropertyName")
private var _FormatImageRight: ImageVector? = null
