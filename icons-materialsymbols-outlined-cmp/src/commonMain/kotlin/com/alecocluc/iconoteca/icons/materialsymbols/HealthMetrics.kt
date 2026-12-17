package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HealthMetrics: ImageVector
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
                moveTo(280f, 880f)
                lineTo(280f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(680f, 680f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(140f, 450f)
                lineTo(360f, 450f)
                quadTo(367.58f, 450f, 374.39f, 453.61f)
                quadTo(381.21f, 457.22f, 385f, 463f)
                lineTo(431f, 533f)
                lineTo(491f, 351f)
                quadTo(494.08f, 342f, 502.18f, 336f)
                quadTo(510.27f, 330f, 520.29f, 330f)
                quadTo(528f, 330f, 534f, 334f)
                quadTo(540f, 338f, 545f, 344f)
                lineTo(616f, 450f)
                lineTo(820f, 450f)
                lineTo(820f, 340f)
                lineTo(620f, 340f)
                lineTo(620f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 450f)
                close()
                moveTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 510f)
                lineTo(600f, 510f)
                quadTo(592f, 510f, 586f, 506f)
                quadTo(580f, 502f, 575f, 496f)
                lineTo(529f, 427f)
                lineTo(468f, 609f)
                quadTo(465.03f, 618f, 456.85f, 624f)
                quadTo(448.67f, 630f, 439f, 630f)
                quadTo(431f, 630f, 425f, 626f)
                quadTo(419f, 622f, 415f, 616f)
                lineTo(344f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 620f)
                lineTo(340f, 620f)
                lineTo(340f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _HealthMetrics!!
    }

@Suppress("ObjectPropertyName")
private var _HealthMetrics: ImageVector? = null
