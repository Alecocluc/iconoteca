package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PenSize2: ImageVector
    get() {
        if (_PenSize2 != null) {
            return _PenSize2!!
        }
        _PenSize2 = ImageVector.Builder(
            name = "PenSize2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(203f, 727f)
                quadTo(203f, 715f, 212f, 706f)
                lineTo(706f, 212f)
                quadTo(714f, 204f, 726.5f, 203.5f)
                quadTo(739f, 203f, 748f, 212f)
                quadTo(757f, 221f, 757f, 233f)
                quadTo(757f, 245f, 748f, 254f)
                lineTo(254f, 748f)
                quadTo(245f, 757f, 233f, 757f)
                quadTo(221f, 757f, 212f, 748f)
                quadTo(203f, 739f, 203f, 727f)
                close()
            }
        }.build()
        return _PenSize2!!
    }

@Suppress("ObjectPropertyName")
private var _PenSize2: ImageVector? = null
