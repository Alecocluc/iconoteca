package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Crop219: ImageVector
    get() {
        if (_Crop219 != null) {
            return _Crop219!!
        }
        _Crop219 = ImageVector.Builder(
            name = "Crop219",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 680f)
                quadTo(116f, 680f, 98f, 662f)
                quadTo(80f, 644f, 80f, 620f)
                lineTo(80f, 340f)
                quadTo(80f, 316f, 98f, 298f)
                quadTo(116f, 280f, 140f, 280f)
                lineTo(820f, 280f)
                quadTo(844f, 280f, 862f, 298f)
                quadTo(880f, 316f, 880f, 340f)
                lineTo(880f, 620f)
                quadTo(880f, 644f, 862f, 662f)
                quadTo(844f, 680f, 820f, 680f)
                lineTo(140f, 680f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
            }
        }.build()
        return _Crop219!!
    }

@Suppress("ObjectPropertyName")
private var _Crop219: ImageVector? = null
