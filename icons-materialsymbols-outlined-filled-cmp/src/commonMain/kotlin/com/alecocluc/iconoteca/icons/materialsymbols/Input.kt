package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Input: ImageVector
    get() {
        if (_Input != null) {
            return _Input!!
        }
        _Input = ImageVector.Builder(
            name = "Input",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 571f)
                lineTo(140f, 571f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 391f)
                lineTo(80f, 391f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(459f, 657f)
                lineTo(416f, 614f)
                lineTo(519f, 511f)
                lineTo(80f, 511f)
                lineTo(80f, 451f)
                lineTo(519f, 451f)
                lineTo(416f, 348f)
                lineTo(459f, 305f)
                lineTo(635f, 481f)
                lineTo(459f, 657f)
                close()
            }
        }.build()
        return _Input!!
    }

@Suppress("ObjectPropertyName")
private var _Input: ImageVector? = null
