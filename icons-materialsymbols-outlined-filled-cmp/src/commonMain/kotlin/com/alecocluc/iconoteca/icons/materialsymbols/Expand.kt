package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Expand: ImageVector
    get() {
        if (_Expand != null) {
            return _Expand!!
        }
        _Expand = ImageVector.Builder(
            name = "Expand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(800f, 820f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(482f, 780f)
                lineTo(330f, 628f)
                lineTo(373f, 585f)
                lineTo(452f, 664f)
                lineTo(452f, 296f)
                lineTo(373f, 375f)
                lineTo(330f, 332f)
                lineTo(482f, 180f)
                lineTo(634f, 332f)
                lineTo(591f, 375f)
                lineTo(512f, 296f)
                lineTo(512f, 664f)
                lineTo(591f, 585f)
                lineTo(634f, 628f)
                lineTo(482f, 780f)
                close()
                moveTo(160f, 140f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 140f)
                lineTo(160f, 140f)
                close()
            }
        }.build()
        return _Expand!!
    }

@Suppress("ObjectPropertyName")
private var _Expand: ImageVector? = null
