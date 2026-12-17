package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCell4BarPlus: ImageVector
    get() {
        if (_AndroidCell4BarPlus != null) {
            return _AndroidCell4BarPlus!!
        }
        _AndroidCell4BarPlus = ImageVector.Builder(
            name = "AndroidCell4BarPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 800f)
                lineTo(60f, 492f)
                lineTo(160f, 492f)
                lineTo(160f, 800f)
                lineTo(60f, 800f)
                close()
                moveTo(307f, 800f)
                lineTo(307f, 389f)
                lineTo(407f, 389f)
                lineTo(407f, 800f)
                lineTo(307f, 800f)
                close()
                moveTo(800f, 500f)
                lineTo(800f, 161f)
                lineTo(900f, 161f)
                lineTo(900f, 505f)
                quadTo(876f, 497f, 850.5f, 496f)
                quadTo(825f, 495f, 800f, 500f)
                close()
                moveTo(553f, 800f)
                lineTo(553f, 285f)
                lineTo(653f, 285f)
                lineTo(653f, 610f)
                quadTo(642f, 632f, 636f, 656f)
                quadTo(630f, 680f, 630f, 706f)
                quadTo(630f, 732.13f, 635.5f, 755.56f)
                quadTo(641f, 779f, 652f, 800f)
                lineTo(553f, 800f)
                close()
                moveTo(810f, 816f)
                lineTo(810f, 736f)
                lineTo(730f, 736f)
                lineTo(730f, 676f)
                lineTo(810f, 676f)
                lineTo(810f, 596f)
                lineTo(870f, 596f)
                lineTo(870f, 676f)
                lineTo(950f, 676f)
                lineTo(950f, 736f)
                lineTo(870f, 736f)
                lineTo(870f, 816f)
                lineTo(810f, 816f)
                close()
            }
        }.build()
        return _AndroidCell4BarPlus!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCell4BarPlus: ImageVector? = null
