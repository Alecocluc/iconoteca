package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocalDining: ImageVector
    get() {
        if (_LocalDining != null) {
            return _LocalDining!!
        }
        _LocalDining = ImageVector.Builder(
            name = "LocalDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165f, 840f)
                lineTo(123f, 798f)
                lineTo(543f, 378f)
                quadTo(521f, 330f, 533f, 278.5f)
                quadTo(545f, 227f, 590f, 182f)
                quadTo(635f, 138f, 699f, 125.5f)
                quadTo(763f, 113f, 804f, 154f)
                quadTo(846f, 196f, 832.5f, 259f)
                quadTo(819f, 322f, 772f, 370f)
                quadTo(731f, 412f, 680.5f, 425f)
                quadTo(630f, 438f, 586f, 419f)
                lineTo(519f, 486f)
                lineTo(831f, 798f)
                lineTo(789f, 840f)
                lineTo(477f, 528f)
                lineTo(165f, 840f)
                close()
                moveTo(290f, 489f)
                lineTo(171f, 370f)
                quadTo(120f, 319f, 118f, 249f)
                quadTo(116f, 179f, 164f, 125f)
                lineTo(409f, 370f)
                lineTo(290f, 489f)
                close()
            }
        }.build()
        return _LocalDining!!
    }

@Suppress("ObjectPropertyName")
private var _LocalDining: ImageVector? = null
