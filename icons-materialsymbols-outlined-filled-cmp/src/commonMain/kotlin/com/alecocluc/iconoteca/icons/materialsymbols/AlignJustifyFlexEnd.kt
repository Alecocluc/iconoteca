package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignJustifyFlexEnd: ImageVector
    get() {
        if (_AlignJustifyFlexEnd != null) {
            return _AlignJustifyFlexEnd!!
        }
        _AlignJustifyFlexEnd = ImageVector.Builder(
            name = "AlignJustifyFlexEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 880f)
                lineTo(820f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                close()
                moveTo(570f, 670f)
                lineTo(570f, 290f)
                lineTo(670f, 290f)
                lineTo(670f, 670f)
                lineTo(570f, 670f)
                close()
                moveTo(330f, 670f)
                lineTo(330f, 290f)
                lineTo(430f, 290f)
                lineTo(430f, 670f)
                lineTo(330f, 670f)
                close()
            }
        }.build()
        return _AlignJustifyFlexEnd!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifyFlexEnd: ImageVector? = null
