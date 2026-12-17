package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Steppers: ImageVector
    get() {
        if (_Steppers != null) {
            return _Steppers!!
        }
        _Steppers = ImageVector.Builder(
            name = "Steppers",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(98f, 562f)
                quadTo(65f, 529f, 65f, 480f)
                quadTo(65f, 431f, 98f, 398f)
                quadTo(131f, 365f, 180f, 365f)
                quadTo(229f, 365f, 262f, 398f)
                quadTo(295f, 431f, 295f, 480f)
                quadTo(295f, 529f, 262f, 562f)
                quadTo(229f, 595f, 180f, 595f)
                quadTo(131f, 595f, 98f, 562f)
                close()
                moveTo(219.5f, 519.5f)
                quadTo(235f, 504f, 235f, 480f)
                quadTo(235f, 456f, 219.5f, 440.5f)
                quadTo(204f, 425f, 180f, 425f)
                quadTo(156f, 425f, 140.5f, 440.5f)
                quadTo(125f, 456f, 125f, 480f)
                quadTo(125f, 504f, 140.5f, 519.5f)
                quadTo(156f, 535f, 180f, 535f)
                quadTo(204f, 535f, 219.5f, 519.5f)
                close()
                moveTo(398f, 562f)
                quadTo(365f, 529f, 365f, 480f)
                quadTo(365f, 431f, 398f, 398f)
                quadTo(431f, 365f, 480f, 365f)
                quadTo(529f, 365f, 562f, 398f)
                quadTo(595f, 431f, 595f, 480f)
                quadTo(595f, 529f, 562f, 562f)
                quadTo(529f, 595f, 480f, 595f)
                quadTo(431f, 595f, 398f, 562f)
                close()
                moveTo(519.5f, 519.5f)
                quadTo(535f, 504f, 535f, 480f)
                quadTo(535f, 456f, 519.5f, 440.5f)
                quadTo(504f, 425f, 480f, 425f)
                quadTo(456f, 425f, 440.5f, 440.5f)
                quadTo(425f, 456f, 425f, 480f)
                quadTo(425f, 504f, 440.5f, 519.5f)
                quadTo(456f, 535f, 480f, 535f)
                quadTo(504f, 535f, 519.5f, 519.5f)
                close()
                moveTo(698f, 562f)
                quadTo(665f, 529f, 665f, 480f)
                quadTo(665f, 431f, 698f, 398f)
                quadTo(731f, 365f, 780f, 365f)
                quadTo(829f, 365f, 862f, 398f)
                quadTo(895f, 431f, 895f, 480f)
                quadTo(895f, 529f, 862f, 562f)
                quadTo(829f, 595f, 780f, 595f)
                quadTo(731f, 595f, 698f, 562f)
                close()
            }
        }.build()
        return _Steppers!!
    }

@Suppress("ObjectPropertyName")
private var _Steppers: ImageVector? = null
