package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextSelectMoveUp: ImageVector
    get() {
        if (_TextSelectMoveUp != null) {
            return _TextSelectMoveUp!!
        }
        _TextSelectMoveUp = ImageVector.Builder(
            name = "TextSelectMoveUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 840f)
                lineTo(130f, 780f)
                lineTo(830f, 780f)
                lineTo(830f, 840f)
                lineTo(130f, 840f)
                close()
                moveTo(450f, 670f)
                lineTo(450f, 409f)
                lineTo(376f, 482f)
                lineTo(334f, 440f)
                lineTo(480f, 294f)
                lineTo(626f, 440f)
                lineTo(584f, 482f)
                lineTo(510f, 409f)
                lineTo(510f, 670f)
                lineTo(450f, 670f)
                close()
                moveTo(130f, 180f)
                lineTo(130f, 120f)
                lineTo(830f, 120f)
                lineTo(830f, 180f)
                lineTo(130f, 180f)
                close()
            }
        }.build()
        return _TextSelectMoveUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextSelectMoveUp: ImageVector? = null
