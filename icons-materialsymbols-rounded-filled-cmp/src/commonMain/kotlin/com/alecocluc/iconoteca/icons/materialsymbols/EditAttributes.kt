package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EditAttributes: ImageVector
    get() {
        if (_EditAttributes != null) {
            return _EditAttributes!!
        }
        _EditAttributes = ImageVector.Builder(
            name = "EditAttributes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(279f, 680f)
                quadTo(196f, 680f, 137.5f, 621.5f)
                quadTo(79f, 563f, 79f, 480f)
                quadTo(79f, 397f, 137.5f, 338.5f)
                quadTo(196f, 280f, 279f, 280f)
                lineTo(679f, 280f)
                quadTo(762f, 280f, 820.5f, 338.5f)
                quadTo(879f, 397f, 879f, 480f)
                quadTo(879f, 563f, 820.5f, 621.5f)
                quadTo(762f, 680f, 679f, 680f)
                lineTo(279f, 680f)
                close()
                moveTo(343f, 551f)
                lineTo(446f, 448f)
                quadTo(454f, 440.09f, 454f, 429.55f)
                quadTo(454f, 419f, 446f, 411f)
                quadTo(438f, 403f, 427.82f, 403f)
                quadTo(417.64f, 403f, 410f, 411f)
                lineTo(322f, 498f)
                lineTo(295f, 471f)
                quadTo(287.36f, 463f, 277.18f, 463f)
                quadTo(267f, 463f, 259f, 470.93f)
                quadTo(251f, 478.86f, 251f, 489.43f)
                quadTo(251f, 500f, 259f, 508f)
                lineTo(301f, 551f)
                quadTo(310f, 560f, 322f, 560f)
                quadTo(334f, 560f, 343f, 551f)
                close()
            }
        }.build()
        return _EditAttributes!!
    }

@Suppress("ObjectPropertyName")
private var _EditAttributes: ImageVector? = null
