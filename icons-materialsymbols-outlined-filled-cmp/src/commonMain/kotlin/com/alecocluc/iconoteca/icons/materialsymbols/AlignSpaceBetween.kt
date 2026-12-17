package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignSpaceBetween: ImageVector
    get() {
        if (_AlignSpaceBetween != null) {
            return _AlignSpaceBetween!!
        }
        _AlignSpaceBetween = ImageVector.Builder(
            name = "AlignSpaceBetween",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 240f)
                lineTo(290f, 140f)
                lineTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(670f, 140f)
                lineTo(670f, 240f)
                lineTo(290f, 240f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(290f, 820f)
                lineTo(290f, 720f)
                lineTo(670f, 720f)
                lineTo(670f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _AlignSpaceBetween!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceBetween: ImageVector? = null
