package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowLeftAlt: ImageVector
    get() {
        if (_ArrowLeftAlt != null) {
            return _ArrowLeftAlt!!
        }
        _ArrowLeftAlt = ImageVector.Builder(
            name = "ArrowLeftAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275f, 510f)
                lineTo(422f, 657f)
                quadTo(431f, 666f, 430.5f, 678f)
                quadTo(430f, 690f, 421f, 699f)
                quadTo(412f, 708f, 400f, 708f)
                quadTo(388f, 708f, 379f, 699f)
                lineTo(181f, 501f)
                quadTo(172f, 492f, 172f, 480f)
                quadTo(172f, 468f, 181f, 459f)
                lineTo(380f, 260f)
                quadTo(389f, 251f, 401f, 251f)
                quadTo(413f, 251f, 422f, 260f)
                quadTo(431f, 269f, 431f, 281.5f)
                quadTo(431f, 294f, 422f, 303f)
                lineTo(275f, 450f)
                lineTo(771f, 450f)
                quadTo(784f, 450f, 792.5f, 458.5f)
                quadTo(801f, 467f, 801f, 480f)
                quadTo(801f, 493f, 792.5f, 501.5f)
                quadTo(784f, 510f, 771f, 510f)
                lineTo(275f, 510f)
                close()
            }
        }.build()
        return _ArrowLeftAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeftAlt: ImageVector? = null
