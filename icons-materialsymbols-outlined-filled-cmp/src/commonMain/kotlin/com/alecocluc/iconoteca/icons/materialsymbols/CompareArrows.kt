package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CompareArrows: ImageVector
    get() {
        if (_CompareArrows != null) {
            return _CompareArrows!!
        }
        _CompareArrows = ImageVector.Builder(
            name = "CompareArrows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(317f, 800f)
                lineTo(275f, 758f)
                lineTo(396f, 637f)
                lineTo(80f, 637f)
                lineTo(80f, 577f)
                lineTo(396f, 577f)
                lineTo(275f, 456f)
                lineTo(317f, 414f)
                lineTo(510f, 607f)
                lineTo(317f, 800f)
                close()
                moveTo(643f, 546f)
                lineTo(450f, 353f)
                lineTo(643f, 160f)
                lineTo(685f, 202f)
                lineTo(564f, 323f)
                lineTo(880f, 323f)
                lineTo(880f, 383f)
                lineTo(564f, 383f)
                lineTo(685f, 504f)
                lineTo(643f, 546f)
                close()
            }
        }.build()
        return _CompareArrows!!
    }

@Suppress("ObjectPropertyName")
private var _CompareArrows: ImageVector? = null
