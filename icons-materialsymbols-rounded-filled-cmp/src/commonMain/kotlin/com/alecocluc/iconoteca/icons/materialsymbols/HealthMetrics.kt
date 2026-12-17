package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HealthMetrics: ImageVector
    get() {
        if (_HealthMetrics != null) {
            return _HealthMetrics!!
        }
        _HealthMetrics = ImageVector.Builder(
            name = "HealthMetrics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 880f)
                quadTo(315.25f, 880f, 297.63f, 862.37f)
                quadTo(280f, 844.75f, 280f, 820f)
                lineTo(280f, 680f)
                lineTo(140f, 680f)
                quadTo(115.25f, 680f, 97.63f, 662.37f)
                quadTo(80f, 644.75f, 80f, 620f)
                lineTo(80f, 510f)
                lineTo(344f, 510f)
                lineTo(415f, 616f)
                quadTo(419f, 622f, 425f, 626f)
                quadTo(431f, 630f, 438.83f, 630f)
                quadTo(449f, 630f, 457.04f, 624f)
                quadTo(465.08f, 618f, 468f, 609f)
                lineTo(529f, 427f)
                lineTo(575f, 496f)
                quadTo(580f, 502f, 586f, 506f)
                quadTo(592f, 510f, 600f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 620f)
                quadTo(880f, 644.75f, 862.38f, 662.37f)
                quadTo(844.75f, 680f, 820f, 680f)
                lineTo(680f, 680f)
                lineTo(680f, 820f)
                quadTo(680f, 844.75f, 662.38f, 862.37f)
                quadTo(644.75f, 880f, 620f, 880f)
                lineTo(340f, 880f)
                close()
                moveTo(431f, 533f)
                lineTo(385f, 463f)
                quadTo(381.21f, 457.22f, 374.39f, 453.61f)
                quadTo(367.58f, 450f, 360f, 450f)
                lineTo(80f, 450f)
                lineTo(80f, 340f)
                quadTo(80f, 315.25f, 97.63f, 297.62f)
                quadTo(115.25f, 280f, 140f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 140f)
                quadTo(280f, 115.25f, 297.63f, 97.62f)
                quadTo(315.25f, 80f, 340f, 80f)
                lineTo(620f, 80f)
                quadTo(644.75f, 80f, 662.38f, 97.62f)
                quadTo(680f, 115.25f, 680f, 140f)
                lineTo(680f, 280f)
                lineTo(820f, 280f)
                quadTo(844.75f, 280f, 862.38f, 297.62f)
                quadTo(880f, 315.25f, 880f, 340f)
                lineTo(880f, 450f)
                lineTo(616f, 450f)
                lineTo(545f, 344f)
                quadTo(540f, 338f, 534f, 334f)
                quadTo(528f, 330f, 520.29f, 330f)
                quadTo(510.27f, 330f, 502.18f, 336f)
                quadTo(494.08f, 342f, 491f, 351f)
                lineTo(431f, 533f)
                close()
            }
        }.build()
        return _HealthMetrics!!
    }

@Suppress("ObjectPropertyName")
private var _HealthMetrics: ImageVector? = null
