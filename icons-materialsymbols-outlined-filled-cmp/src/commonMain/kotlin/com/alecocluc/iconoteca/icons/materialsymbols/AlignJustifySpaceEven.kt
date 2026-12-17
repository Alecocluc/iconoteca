package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignJustifySpaceEven: ImageVector
    get() {
        if (_AlignJustifySpaceEven != null) {
            return _AlignJustifySpaceEven!!
        }
        _AlignJustifySpaceEven = ImageVector.Builder(
            name = "AlignJustifySpaceEven",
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
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(140f, 80f)
                lineTo(140f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(570f, 670f)
                lineTo(570f, 290f)
                lineTo(670f, 290f)
                lineTo(670f, 670f)
                lineTo(570f, 670f)
                close()
                moveTo(290f, 670f)
                lineTo(290f, 290f)
                lineTo(390f, 290f)
                lineTo(390f, 670f)
                lineTo(290f, 670f)
                close()
            }
        }.build()
        return _AlignJustifySpaceEven!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifySpaceEven: ImageVector? = null
