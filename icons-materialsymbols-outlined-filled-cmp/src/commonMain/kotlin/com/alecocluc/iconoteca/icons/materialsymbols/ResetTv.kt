package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetTv: ImageVector
    get() {
        if (_ResetTv != null) {
            return _ResetTv!!
        }
        _ResetTv = ImageVector.Builder(
            name = "ResetTv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(115f, 760f, 97.5f, 742.5f)
                quadTo(80f, 725f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 155f, 97.5f, 137.5f)
                quadTo(115f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(845f, 120f, 862.5f, 137.5f)
                quadTo(880f, 155f, 880f, 180f)
                lineTo(880f, 407f)
                lineTo(487f, 407f)
                lineTo(577f, 317f)
                lineTo(535f, 275f)
                lineTo(373f, 437f)
                lineTo(535f, 598f)
                lineTo(577f, 556f)
                lineTo(487f, 467f)
                lineTo(880f, 467f)
                lineTo(880f, 700f)
                quadTo(880f, 725f, 862.5f, 742.5f)
                quadTo(845f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
            }
        }.build()
        return _ResetTv!!
    }

@Suppress("ObjectPropertyName")
private var _ResetTv: ImageVector? = null
