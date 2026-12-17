package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ViewRealSize: ImageVector
    get() {
        if (_ViewRealSize != null) {
            return _ViewRealSize!!
        }
        _ViewRealSize = ImageVector.Builder(
            name = "ViewRealSize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(292.5f, 671.37f)
                quadTo(284f, 662.75f, 284f, 650f)
                lineTo(284f, 340f)
                lineTo(230f, 340f)
                quadTo(217.25f, 340f, 208.63f, 331.32f)
                quadTo(200f, 322.65f, 200f, 309.82f)
                quadTo(200f, 297f, 208.63f, 288.5f)
                quadTo(217.25f, 280f, 230f, 280f)
                lineTo(299f, 280f)
                quadTo(317.75f, 280f, 330.88f, 293.12f)
                quadTo(344f, 306.25f, 344f, 325f)
                lineTo(344f, 650f)
                quadTo(344f, 662.75f, 335.32f, 671.37f)
                quadTo(326.65f, 680f, 313.82f, 680f)
                quadTo(301f, 680f, 292.5f, 671.37f)
                close()
                moveTo(668.5f, 671.37f)
                quadTo(660f, 662.75f, 660f, 650f)
                lineTo(660f, 340f)
                lineTo(606f, 340f)
                quadTo(593.25f, 340f, 584.63f, 331.32f)
                quadTo(576f, 322.65f, 576f, 309.82f)
                quadTo(576f, 297f, 584.63f, 288.5f)
                quadTo(593.25f, 280f, 606f, 280f)
                lineTo(675f, 280f)
                quadTo(693.75f, 280f, 706.88f, 293.12f)
                quadTo(720f, 306.25f, 720f, 325f)
                lineTo(720f, 650f)
                quadTo(720f, 662.75f, 711.32f, 671.37f)
                quadTo(702.65f, 680f, 689.82f, 680f)
                quadTo(677f, 680f, 668.5f, 671.37f)
                close()
                moveTo(459.5f, 501.32f)
                quadTo(451f, 492.65f, 451f, 479.82f)
                quadTo(451f, 467f, 459.68f, 458.5f)
                quadTo(468.35f, 450f, 481.18f, 450f)
                quadTo(494f, 450f, 502.5f, 458.68f)
                quadTo(511f, 467.35f, 511f, 480.18f)
                quadTo(511f, 493f, 502.32f, 501.5f)
                quadTo(493.65f, 510f, 480.82f, 510f)
                quadTo(468f, 510f, 459.5f, 501.32f)
                close()
                moveTo(459.5f, 671.32f)
                quadTo(451f, 662.65f, 451f, 649.82f)
                quadTo(451f, 637f, 459.68f, 628.5f)
                quadTo(468.35f, 620f, 481.18f, 620f)
                quadTo(494f, 620f, 502.5f, 628.68f)
                quadTo(511f, 637.35f, 511f, 650.18f)
                quadTo(511f, 663f, 502.32f, 671.5f)
                quadTo(493.65f, 680f, 480.82f, 680f)
                quadTo(468f, 680f, 459.5f, 671.32f)
                close()
            }
        }.build()
        return _ViewRealSize!!
    }

@Suppress("ObjectPropertyName")
private var _ViewRealSize: ImageVector? = null
