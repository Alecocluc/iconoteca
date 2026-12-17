package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalDining: ImageVector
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
                moveTo(477f, 528f)
                lineTo(186f, 819f)
                quadTo(177f, 828f, 165f, 828f)
                quadTo(153f, 828f, 144f, 819f)
                quadTo(135f, 810f, 135f, 798f)
                quadTo(135f, 786f, 144f, 777f)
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
                lineTo(810f, 777f)
                quadTo(819f, 786f, 819f, 798f)
                quadTo(819f, 810f, 810f, 819f)
                quadTo(801f, 828f, 789f, 828f)
                quadTo(777f, 828f, 768f, 819f)
                lineTo(477f, 528f)
                close()
                moveTo(290f, 489f)
                lineTo(171f, 370f)
                quadTo(128f, 327f, 119.5f, 267f)
                quadTo(111f, 207f, 144f, 156f)
                quadTo(152f, 144f, 165.5f, 142f)
                quadTo(179f, 140f, 190f, 151f)
                lineTo(409f, 370f)
                lineTo(290f, 489f)
                close()
            }
        }.build()
        return _LocalDining!!
    }

@Suppress("ObjectPropertyName")
private var _LocalDining: ImageVector? = null
