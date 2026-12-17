package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignFlexEnd: ImageVector
    get() {
        if (_AlignFlexEnd != null) {
            return _AlignFlexEnd!!
        }
        _AlignFlexEnd = ImageVector.Builder(
            name = "AlignFlexEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 880f)
                quadTo(97.25f, 880f, 88.63f, 871.32f)
                quadTo(80f, 862.65f, 80f, 849.82f)
                quadTo(80f, 837f, 88.63f, 828.5f)
                quadTo(97.25f, 820f, 110f, 820f)
                lineTo(850f, 820f)
                quadTo(862.75f, 820f, 871.38f, 828.68f)
                quadTo(880f, 837.35f, 880f, 850.18f)
                quadTo(880f, 863f, 871.38f, 871.5f)
                quadTo(862.75f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                close()
                moveTo(460f, 710f)
                quadTo(447.25f, 710f, 438.63f, 701.37f)
                quadTo(430f, 692.75f, 430f, 680f)
                lineTo(430f, 170f)
                quadTo(430f, 157.25f, 438.63f, 148.62f)
                quadTo(447.25f, 140f, 460f, 140f)
                lineTo(500f, 140f)
                quadTo(512.75f, 140f, 521.38f, 148.62f)
                quadTo(530f, 157.25f, 530f, 170f)
                lineTo(530f, 680f)
                quadTo(530f, 692.75f, 521.38f, 701.37f)
                quadTo(512.75f, 710f, 500f, 710f)
                lineTo(460f, 710f)
                close()
            }
        }.build()
        return _AlignFlexEnd!!
    }

@Suppress("ObjectPropertyName")
private var _AlignFlexEnd: ImageVector? = null
