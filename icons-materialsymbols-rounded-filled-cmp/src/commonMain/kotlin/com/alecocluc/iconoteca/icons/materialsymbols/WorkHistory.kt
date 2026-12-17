package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WorkHistory: ImageVector
    get() {
        if (_WorkHistory != null) {
            return _WorkHistory!!
        }
        _WorkHistory = ImageVector.Builder(
            name = "WorkHistory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(584f, 856f)
                quadTo(527f, 799f, 527f, 720f)
                quadTo(527f, 641f, 584f, 584f)
                quadTo(641f, 527f, 720f, 527f)
                quadTo(799f, 527f, 856f, 584f)
                quadTo(913f, 641f, 913f, 720f)
                quadTo(913f, 799f, 856f, 856f)
                quadTo(799f, 913f, 720f, 913f)
                quadTo(641f, 913f, 584f, 856f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 117f, 338f, 98.5f)
                quadTo(356f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98.5f)
                quadTo(640f, 117f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 482f)
                quadTo(880f, 496f, 868f, 502.5f)
                quadTo(856f, 509f, 845f, 501f)
                quadTo(816f, 484f, 784.5f, 475.5f)
                quadTo(753f, 467f, 720f, 467f)
                quadTo(616f, 467f, 541.5f, 541.5f)
                quadTo(467f, 616f, 467f, 720f)
                quadTo(467f, 744f, 470.5f, 764.5f)
                quadTo(474f, 785f, 482f, 805f)
                quadTo(487f, 818f, 480f, 829f)
                quadTo(473f, 840f, 459f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(737f, 718f)
                lineTo(737f, 615f)
                quadTo(737f, 606f, 731f, 600f)
                quadTo(725f, 594f, 716f, 594f)
                quadTo(707f, 594f, 701f, 600f)
                quadTo(695f, 606f, 695f, 615f)
                lineTo(695f, 717f)
                quadTo(695f, 723f, 697.5f, 728.5f)
                quadTo(700f, 734f, 705f, 739f)
                lineTo(781f, 809f)
                quadTo(786f, 814f, 794f, 813.5f)
                quadTo(802f, 813f, 807f, 808f)
                quadTo(813f, 802f, 812.5f, 794f)
                quadTo(812f, 786f, 806f, 781f)
                lineTo(737f, 718f)
                close()
            }
        }.build()
        return _WorkHistory!!
    }

@Suppress("ObjectPropertyName")
private var _WorkHistory: ImageVector? = null
