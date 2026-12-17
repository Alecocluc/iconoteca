package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PenSize3: ImageVector
    get() {
        if (_PenSize3 != null) {
            return _PenSize3!!
        }
        _PenSize3 = ImageVector.Builder(
            name = "PenSize3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218f, 742f)
                quadTo(204f, 727f, 204f, 706.5f)
                quadTo(204f, 686f, 218f, 672f)
                lineTo(672f, 218f)
                quadTo(686f, 204f, 707f, 204f)
                quadTo(728f, 204f, 742f, 218f)
                quadTo(756f, 232f, 756f, 253f)
                quadTo(756f, 274f, 742f, 288f)
                lineTo(288f, 742f)
                quadTo(274f, 756f, 253f, 756f)
                quadTo(232f, 756f, 218f, 742f)
                close()
            }
        }.build()
        return _PenSize3!!
    }

@Suppress("ObjectPropertyName")
private var _PenSize3: ImageVector? = null
