package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ViewKanban: ImageVector
    get() {
        if (_ViewKanban != null) {
            return _ViewKanban!!
        }
        _ViewKanban = ImageVector.Builder(
            name = "ViewKanban",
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
                moveTo(287.5f, 285.62f)
                quadTo(279f, 294.25f, 279f, 307f)
                lineTo(279f, 653f)
                quadTo(279f, 665.75f, 287.68f, 674.37f)
                quadTo(296.35f, 683f, 309.18f, 683f)
                quadTo(322f, 683f, 330.5f, 674.37f)
                quadTo(339f, 665.75f, 339f, 653f)
                lineTo(339f, 307f)
                quadTo(339f, 294.25f, 330.32f, 285.62f)
                quadTo(321.65f, 277f, 308.82f, 277f)
                quadTo(296f, 277f, 287.5f, 285.62f)
                close()
                moveTo(629.5f, 285.62f)
                quadTo(621f, 294.25f, 621f, 307f)
                lineTo(621f, 573f)
                quadTo(621f, 585.75f, 629.68f, 594.37f)
                quadTo(638.35f, 603f, 651.18f, 603f)
                quadTo(664f, 603f, 672.5f, 594.37f)
                quadTo(681f, 585.75f, 681f, 573f)
                lineTo(681f, 307f)
                quadTo(681f, 294.25f, 672.32f, 285.62f)
                quadTo(663.65f, 277f, 650.82f, 277f)
                quadTo(638f, 277f, 629.5f, 285.62f)
                close()
                moveTo(458.5f, 285.62f)
                quadTo(450f, 294.25f, 450f, 307f)
                lineTo(450f, 453f)
                quadTo(450f, 465.75f, 458.68f, 474.37f)
                quadTo(467.35f, 483f, 480.18f, 483f)
                quadTo(493f, 483f, 501.5f, 474.37f)
                quadTo(510f, 465.75f, 510f, 453f)
                lineTo(510f, 307f)
                quadTo(510f, 294.25f, 501.32f, 285.62f)
                quadTo(492.65f, 277f, 479.82f, 277f)
                quadTo(467f, 277f, 458.5f, 285.62f)
                close()
            }
        }.build()
        return _ViewKanban!!
    }

@Suppress("ObjectPropertyName")
private var _ViewKanban: ImageVector? = null
