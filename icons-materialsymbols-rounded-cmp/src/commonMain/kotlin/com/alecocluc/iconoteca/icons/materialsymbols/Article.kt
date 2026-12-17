package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Article: ImageVector
    get() {
        if (_Article != null) {
            return _Article!!
        }
        _Article = ImageVector.Builder(
            name = "Article",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(307f, 681f)
                lineTo(522f, 681f)
                quadTo(534.75f, 681f, 543.38f, 672.32f)
                quadTo(552f, 663.65f, 552f, 650.82f)
                quadTo(552f, 638f, 543.38f, 629.5f)
                quadTo(534.75f, 621f, 522f, 621f)
                lineTo(307f, 621f)
                quadTo(294.25f, 621f, 285.63f, 629.68f)
                quadTo(277f, 638.35f, 277f, 651.18f)
                quadTo(277f, 664f, 285.63f, 672.5f)
                quadTo(294.25f, 681f, 307f, 681f)
                close()
                moveTo(307f, 510f)
                lineTo(653f, 510f)
                quadTo(665.75f, 510f, 674.38f, 501.32f)
                quadTo(683f, 492.65f, 683f, 479.82f)
                quadTo(683f, 467f, 674.38f, 458.5f)
                quadTo(665.75f, 450f, 653f, 450f)
                lineTo(307f, 450f)
                quadTo(294.25f, 450f, 285.63f, 458.68f)
                quadTo(277f, 467.35f, 277f, 480.18f)
                quadTo(277f, 493f, 285.63f, 501.5f)
                quadTo(294.25f, 510f, 307f, 510f)
                close()
                moveTo(307f, 339f)
                lineTo(653f, 339f)
                quadTo(665.75f, 339f, 674.38f, 330.32f)
                quadTo(683f, 321.65f, 683f, 308.82f)
                quadTo(683f, 296f, 674.38f, 287.5f)
                quadTo(665.75f, 279f, 653f, 279f)
                lineTo(307f, 279f)
                quadTo(294.25f, 279f, 285.63f, 287.68f)
                quadTo(277f, 296.35f, 277f, 309.18f)
                quadTo(277f, 322f, 285.63f, 330.5f)
                quadTo(294.25f, 339f, 307f, 339f)
                close()
            }
        }.build()
        return _Article!!
    }

@Suppress("ObjectPropertyName")
private var _Article: ImageVector? = null
