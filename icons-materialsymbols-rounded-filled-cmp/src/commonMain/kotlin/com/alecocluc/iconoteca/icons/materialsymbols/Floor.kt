package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Floor: ImageVector
    get() {
        if (_Floor != null) {
            return _Floor!!
        }
        _Floor = ImageVector.Builder(
            name = "Floor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 810f)
                lineTo(280f, 660f)
                quadTo(280f, 647.25f, 288.63f, 638.62f)
                quadTo(297.25f, 630f, 310f, 630f)
                lineTo(460f, 630f)
                lineTo(460f, 480f)
                quadTo(460f, 467.25f, 468.63f, 458.62f)
                quadTo(477.25f, 450f, 490f, 450f)
                lineTo(640f, 450f)
                lineTo(640f, 300f)
                quadTo(640f, 287.25f, 648.63f, 278.62f)
                quadTo(657.25f, 270f, 670f, 270f)
                lineTo(820f, 270f)
                lineTo(820f, 150f)
                quadTo(820f, 137.25f, 828.68f, 128.62f)
                quadTo(837.35f, 120f, 850.18f, 120f)
                quadTo(863f, 120f, 871.5f, 128.62f)
                quadTo(880f, 137.25f, 880f, 150f)
                lineTo(880f, 300f)
                quadTo(880f, 312.75f, 871.38f, 321.37f)
                quadTo(862.75f, 330f, 850f, 330f)
                lineTo(700f, 330f)
                lineTo(700f, 480f)
                quadTo(700f, 492.75f, 691.38f, 501.37f)
                quadTo(682.75f, 510f, 670f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 660f)
                quadTo(520f, 672.75f, 511.38f, 681.37f)
                quadTo(502.75f, 690f, 490f, 690f)
                lineTo(340f, 690f)
                lineTo(340f, 840f)
                quadTo(340f, 852.75f, 331.38f, 861.37f)
                quadTo(322.75f, 870f, 310f, 870f)
                lineTo(160f, 870f)
                quadTo(147.25f, 870f, 138.63f, 861.32f)
                quadTo(130f, 852.65f, 130f, 839.82f)
                quadTo(130f, 827f, 138.63f, 818.5f)
                quadTo(147.25f, 810f, 160f, 810f)
                lineTo(280f, 810f)
                close()
            }
        }.build()
        return _Floor!!
    }

@Suppress("ObjectPropertyName")
private var _Floor: ImageVector? = null
