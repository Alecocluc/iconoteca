package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddColumnRight: ImageVector
    get() {
        if (_AddColumnRight != null) {
            return _AddColumnRight!!
        }
        _AddColumnRight = ImageVector.Builder(
            name = "AddColumnRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 120f)
                lineTo(409f, 120f)
                lineTo(409f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(469f, 840f)
                lineTo(469f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 272f)
                quadTo(792.5f, 271f, 785.38f, 270.5f)
                quadTo(778.25f, 270f, 770f, 270f)
                quadTo(682f, 270f, 621f, 330.9f)
                quadTo(560f, 391.8f, 560f, 480f)
                quadTo(560f, 568.2f, 621.5f, 629.1f)
                quadTo(683f, 690f, 770f, 690f)
                quadTo(778.25f, 690f, 785.38f, 689.5f)
                quadTo(792.5f, 689f, 800f, 688f)
                lineTo(800f, 840f)
                lineTo(469f, 840f)
                close()
                moveTo(740f, 590f)
                lineTo(740f, 510f)
                lineTo(660f, 510f)
                lineTo(660f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 370f)
                lineTo(800f, 370f)
                lineTo(800f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(800f, 510f)
                lineTo(800f, 590f)
                lineTo(740f, 590f)
                close()
            }
        }.build()
        return _AddColumnRight!!
    }

@Suppress("ObjectPropertyName")
private var _AddColumnRight: ImageVector? = null
