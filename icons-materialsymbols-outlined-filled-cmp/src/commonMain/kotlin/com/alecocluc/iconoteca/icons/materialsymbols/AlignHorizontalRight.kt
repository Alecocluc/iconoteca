package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignHorizontalRight: ImageVector
    get() {
        if (_AlignHorizontalRight != null) {
            return _AlignHorizontalRight!!
        }
        _AlignHorizontalRight = ImageVector.Builder(
            name = "AlignHorizontalRight",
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
                moveTo(320f, 670f)
                lineTo(320f, 570f)
                lineTo(720f, 570f)
                lineTo(720f, 670f)
                lineTo(320f, 670f)
                close()
                moveTo(80f, 390f)
                lineTo(80f, 290f)
                lineTo(720f, 290f)
                lineTo(720f, 390f)
                lineTo(80f, 390f)
                close()
            }
        }.build()
        return _AlignHorizontalRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalRight: ImageVector? = null
