package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(455f, 801f)
                quadTo(443f, 796f, 434f, 785f)
                lineTo(105f, 390f)
                quadTo(98f, 382f, 94.5f, 372.5f)
                quadTo(91f, 363f, 91f, 352f)
                quadTo(91f, 345f, 93f, 338.5f)
                quadTo(95f, 332f, 98f, 325f)
                lineTo(183f, 153f)
                quadTo(191f, 138f, 205.5f, 129f)
                quadTo(220f, 120f, 237f, 120f)
                lineTo(723f, 120f)
                quadTo(740f, 120f, 754.5f, 129f)
                quadTo(769f, 138f, 777f, 153f)
                lineTo(862f, 325f)
                quadTo(865f, 332f, 867f, 338.5f)
                quadTo(869f, 345f, 869f, 352f)
                quadTo(869f, 363f, 865.5f, 372.5f)
                quadTo(862f, 382f, 855f, 390f)
                lineTo(526f, 785f)
                quadTo(517f, 796f, 505f, 801f)
                quadTo(493f, 806f, 480f, 806f)
                quadTo(467f, 806f, 455f, 801f)
                close()
                moveTo(368f, 330f)
                lineTo(592f, 330f)
                lineTo(517f, 180f)
                lineTo(443f, 180f)
                lineTo(368f, 330f)
                close()
                moveTo(450f, 711f)
                lineTo(450f, 390f)
                lineTo(183f, 390f)
                lineTo(450f, 711f)
                close()
                moveTo(510f, 711f)
                lineTo(777f, 390f)
                lineTo(510f, 390f)
                lineTo(510f, 711f)
                close()
                moveTo(659f, 330f)
                lineTo(795f, 330f)
                lineTo(720f, 180f)
                lineTo(584f, 180f)
                lineTo(659f, 330f)
                close()
                moveTo(165f, 330f)
                lineTo(301f, 330f)
                lineTo(376f, 180f)
                lineTo(240f, 180f)
                lineTo(165f, 330f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
