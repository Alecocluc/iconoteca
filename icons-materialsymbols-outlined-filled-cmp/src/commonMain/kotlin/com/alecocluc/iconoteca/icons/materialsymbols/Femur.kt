package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Femur: ImageVector
    get() {
        if (_Femur != null) {
            return _Femur!!
        }
        _Femur = ImageVector.Builder(
            name = "Femur",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(396f, 884f)
                quadTo(352f, 884f, 318.5f, 856f)
                quadTo(285f, 828f, 277f, 784f)
                quadTo(274f, 767f, 264f, 755.5f)
                quadTo(254f, 744f, 234f, 744f)
                quadTo(230f, 744f, 227f, 744.5f)
                quadTo(224f, 745f, 222f, 745f)
                quadTo(167f, 755f, 123f, 719f)
                quadTo(79f, 683f, 79f, 626f)
                quadTo(79f, 583f, 106.5f, 549f)
                quadTo(134f, 515f, 179f, 507f)
                lineTo(297f, 487f)
                lineTo(431f, 295f)
                quadTo(432f, 295f, 431.5f, 295.5f)
                lineTo(431f, 296f)
                quadTo(417f, 281f, 408.5f, 262.5f)
                quadTo(400f, 244f, 400f, 223f)
                quadTo(400f, 181f, 428f, 153f)
                quadTo(456f, 125f, 497f, 125f)
                quadTo(523f, 125f, 541f, 134f)
                quadTo(559f, 143f, 567f, 149f)
                quadTo(577f, 156f, 589f, 159f)
                quadTo(601f, 162f, 614f, 162f)
                quadTo(622f, 138f, 639.5f, 119f)
                quadTo(657f, 100f, 681f, 91f)
                quadTo(725f, 74f, 766f, 94f)
                quadTo(807f, 114f, 823f, 156f)
                lineTo(873f, 296f)
                quadTo(890f, 342f, 868f, 382f)
                quadTo(846f, 422f, 808f, 437f)
                quadTo(774f, 450f, 741f, 439.5f)
                quadTo(708f, 429f, 687f, 404f)
                lineTo(649f, 404f)
                lineTo(494f, 626f)
                lineTo(515f, 742f)
                quadTo(525f, 798f, 489f, 841f)
                quadTo(453f, 884f, 396f, 884f)
                close()
            }
        }.build()
        return _Femur!!
    }

@Suppress("ObjectPropertyName")
private var _Femur: ImageVector? = null
