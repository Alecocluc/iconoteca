package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GoToLine: ImageVector
    get() {
        if (_GoToLine != null) {
            return _GoToLine!!
        }
        _GoToLine = ImageVector.Builder(
            name = "GoToLine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(444.5f, 245.38f)
                quadTo(430f, 230.76f, 430f, 209.88f)
                quadTo(430f, 189f, 444.62f, 174.5f)
                quadTo(459.24f, 160f, 480.12f, 160f)
                quadTo(501f, 160f, 515.5f, 174.62f)
                quadTo(530f, 189.24f, 530f, 210.12f)
                quadTo(530f, 231f, 515.38f, 245.5f)
                quadTo(500.76f, 260f, 479.88f, 260f)
                quadTo(459f, 260f, 444.5f, 245.38f)
                close()
                moveTo(444.5f, 785.38f)
                quadTo(430f, 770.76f, 430f, 749.88f)
                quadTo(430f, 729f, 444.62f, 714.5f)
                quadTo(459.24f, 700f, 480.12f, 700f)
                quadTo(501f, 700f, 515.5f, 714.62f)
                quadTo(530f, 729.24f, 530f, 750.12f)
                quadTo(530f, 771f, 515.38f, 785.5f)
                quadTo(500.76f, 800f, 479.88f, 800f)
                quadTo(459f, 800f, 444.5f, 785.38f)
                close()
            }
        }.build()
        return _GoToLine!!
    }

@Suppress("ObjectPropertyName")
private var _GoToLine: ImageVector? = null
