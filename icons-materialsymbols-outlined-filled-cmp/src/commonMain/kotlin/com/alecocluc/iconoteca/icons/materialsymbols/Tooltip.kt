package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Tooltip: ImageVector
    get() {
        if (_Tooltip != null) {
            return _Tooltip!!
        }
        _Tooltip = ImageVector.Builder(
            name = "Tooltip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(376f, 723f)
                lineTo(140f, 723f)
                quadTo(115f, 723f, 97.5f, 705.5f)
                quadTo(80f, 688f, 80f, 663f)
                lineTo(80f, 140f)
                quadTo(80f, 115f, 97.5f, 97.5f)
                quadTo(115f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(845f, 80f, 862.5f, 97.5f)
                quadTo(880f, 115f, 880f, 140f)
                lineTo(880f, 663f)
                quadTo(880f, 688f, 862.5f, 705.5f)
                quadTo(845f, 723f, 820f, 723f)
                lineTo(584f, 723f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _Tooltip!!
    }

@Suppress("ObjectPropertyName")
private var _Tooltip: ImageVector? = null
