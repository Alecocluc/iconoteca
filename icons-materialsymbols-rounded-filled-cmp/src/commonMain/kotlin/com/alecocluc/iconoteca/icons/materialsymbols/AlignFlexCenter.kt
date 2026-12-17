package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignFlexCenter: ImageVector
    get() {
        if (_AlignFlexCenter != null) {
            return _AlignFlexCenter!!
        }
        _AlignFlexCenter = ImageVector.Builder(
            name = "AlignFlexCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(468.5f, 871.37f)
                quadTo(460f, 862.75f, 460f, 850f)
                lineTo(460f, 530f)
                lineTo(140f, 530f)
                quadTo(127.25f, 530f, 118.63f, 521.37f)
                quadTo(110f, 512.75f, 110f, 500f)
                lineTo(110f, 460f)
                quadTo(110f, 447.25f, 118.63f, 438.62f)
                quadTo(127.25f, 430f, 140f, 430f)
                lineTo(460f, 430f)
                lineTo(460f, 110f)
                quadTo(460f, 97.25f, 468.68f, 88.62f)
                quadTo(477.35f, 80f, 490.18f, 80f)
                quadTo(503f, 80f, 511.5f, 88.62f)
                quadTo(520f, 97.25f, 520f, 110f)
                lineTo(520f, 430f)
                lineTo(820f, 430f)
                quadTo(832.75f, 430f, 841.38f, 438.62f)
                quadTo(850f, 447.25f, 850f, 460f)
                lineTo(850f, 500f)
                quadTo(850f, 512.75f, 841.38f, 521.37f)
                quadTo(832.75f, 530f, 820f, 530f)
                lineTo(520f, 530f)
                lineTo(520f, 850f)
                quadTo(520f, 862.75f, 511.32f, 871.37f)
                quadTo(502.65f, 880f, 489.82f, 880f)
                quadTo(477f, 880f, 468.5f, 871.37f)
                close()
            }
        }.build()
        return _AlignFlexCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignFlexCenter: ImageVector? = null
