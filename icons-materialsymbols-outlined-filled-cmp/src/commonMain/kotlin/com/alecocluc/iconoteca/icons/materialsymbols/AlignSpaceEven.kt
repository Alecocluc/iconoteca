package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignSpaceEven: ImageVector
    get() {
        if (_AlignSpaceEven != null) {
            return _AlignSpaceEven!!
        }
        _AlignSpaceEven = ImageVector.Builder(
            name = "AlignSpaceEven",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(80f, 140f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(290f, 390f)
                lineTo(290f, 290f)
                lineTo(670f, 290f)
                lineTo(670f, 390f)
                lineTo(290f, 390f)
                close()
                moveTo(290f, 670f)
                lineTo(290f, 570f)
                lineTo(670f, 570f)
                lineTo(670f, 670f)
                lineTo(290f, 670f)
                close()
            }
        }.build()
        return _AlignSpaceEven!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceEven: ImageVector? = null
