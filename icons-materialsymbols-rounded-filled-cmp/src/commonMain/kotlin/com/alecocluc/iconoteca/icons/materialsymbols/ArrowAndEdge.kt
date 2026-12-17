package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowAndEdge: ImageVector
    get() {
        if (_ArrowAndEdge != null) {
            return _ArrowAndEdge!!
        }
        _ArrowAndEdge = ImageVector.Builder(
            name = "ArrowAndEdge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 725f)
                lineTo(450f, 500f)
                quadTo(450f, 475.25f, 432.38f, 457.62f)
                quadTo(414.75f, 440f, 390f, 440f)
                lineTo(100f, 440f)
                quadTo(75.25f, 440f, 57.63f, 422.37f)
                quadTo(40f, 404.75f, 40f, 380f)
                lineTo(40f, 150f)
                quadTo(40f, 137.25f, 48.68f, 128.62f)
                quadTo(57.35f, 120f, 70.18f, 120f)
                quadTo(83f, 120f, 91.5f, 128.62f)
                quadTo(100f, 137.25f, 100f, 150f)
                lineTo(100f, 380f)
                lineTo(390f, 380f)
                quadTo(416.82f, 380f, 439.91f, 391f)
                quadTo(463f, 402f, 480f, 421f)
                quadTo(497f, 402f, 520.09f, 391f)
                quadTo(543.18f, 380f, 570f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 150f)
                quadTo(860f, 137.25f, 868.68f, 128.62f)
                quadTo(877.35f, 120f, 890.18f, 120f)
                quadTo(903f, 120f, 911.5f, 128.62f)
                quadTo(920f, 137.25f, 920f, 150f)
                lineTo(920f, 380f)
                quadTo(920f, 404.75f, 902.38f, 422.37f)
                quadTo(884.75f, 440f, 860f, 440f)
                lineTo(570f, 440f)
                quadTo(545.25f, 440f, 527.63f, 457.62f)
                quadTo(510f, 475.25f, 510f, 500f)
                lineTo(510f, 725f)
                lineTo(563f, 673f)
                quadTo(572f, 665f, 584f, 664.5f)
                quadTo(596f, 664f, 605f, 672.61f)
                quadTo(614f, 682f, 614f, 694.1f)
                quadTo(614f, 706.2f, 605f, 715f)
                lineTo(501f, 819f)
                quadTo(492f, 828f, 480f, 828f)
                quadTo(468f, 828f, 459f, 819f)
                lineTo(355f, 715f)
                quadTo(346f, 706f, 346f, 694f)
                quadTo(346f, 682f, 355f, 673f)
                quadTo(364f, 664f, 376.5f, 664f)
                quadTo(389f, 664f, 398f, 673f)
                lineTo(450f, 725f)
                close()
            }
        }.build()
        return _ArrowAndEdge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAndEdge: ImageVector? = null
