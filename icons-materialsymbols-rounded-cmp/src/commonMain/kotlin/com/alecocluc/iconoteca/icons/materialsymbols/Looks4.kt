package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Looks4: ImageVector
    get() {
        if (_Looks4 != null) {
            return _Looks4!!
        }
        _Looks4 = ImageVector.Builder(
            name = "Looks4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 508f)
                lineTo(535f, 653f)
                quadTo(535f, 665.75f, 543.68f, 674.37f)
                quadTo(552.35f, 683f, 565.18f, 683f)
                quadTo(578f, 683f, 586.5f, 674.37f)
                quadTo(595f, 665.75f, 595f, 653f)
                lineTo(595f, 307f)
                quadTo(595f, 294.25f, 586.32f, 285.62f)
                quadTo(577.65f, 277f, 564.82f, 277f)
                quadTo(552f, 277f, 543.5f, 285.62f)
                quadTo(535f, 294.25f, 535f, 307f)
                lineTo(535f, 448f)
                lineTo(425f, 448f)
                lineTo(425f, 307f)
                quadTo(425f, 294.25f, 416.32f, 285.62f)
                quadTo(407.65f, 277f, 394.82f, 277f)
                quadTo(382f, 277f, 373.5f, 285.62f)
                quadTo(365f, 294.25f, 365f, 307f)
                lineTo(365f, 478f)
                quadTo(365f, 490.75f, 373.63f, 499.37f)
                quadTo(382.25f, 508f, 395f, 508f)
                lineTo(535f, 508f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Looks4!!
    }

@Suppress("ObjectPropertyName")
private var _Looks4: ImageVector? = null
