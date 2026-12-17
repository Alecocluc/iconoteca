package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Nutrition: ImageVector
    get() {
        if (_Nutrition != null) {
            return _Nutrition!!
        }
        _Nutrition = ImageVector.Builder(
            name = "Nutrition",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(281.5f, 758.5f)
                quadTo(200f, 677f, 200f, 560f)
                quadTo(200f, 460f, 261.5f, 383.5f)
                quadTo(323f, 307f, 420f, 286f)
                quadTo(394f, 281f, 370f, 271.5f)
                quadTo(346f, 262f, 327f, 243f)
                quadTo(299f, 214f, 289.5f, 176f)
                quadTo(280f, 138f, 280f, 98f)
                lineTo(280f, 80f)
                quadTo(366f, 78f, 428f, 136.5f)
                quadTo(490f, 195f, 489f, 280f)
                quadTo(503f, 237f, 528.5f, 200f)
                quadTo(554f, 163f, 586f, 131f)
                quadTo(595f, 122f, 607f, 122f)
                quadTo(619f, 122f, 628f, 131f)
                quadTo(637f, 140f, 637f, 152f)
                quadTo(637f, 164f, 628f, 173f)
                quadTo(603f, 198f, 583f, 227f)
                quadTo(563f, 256f, 549f, 288f)
                quadTo(643f, 312f, 701.5f, 387.5f)
                quadTo(760f, 463f, 760f, 560f)
                quadTo(760f, 677f, 678.5f, 758.5f)
                quadTo(597f, 840f, 480f, 840f)
                quadTo(363f, 840f, 281.5f, 758.5f)
                close()
                moveTo(636f, 716f)
                quadTo(700f, 652f, 700f, 560f)
                quadTo(700f, 468f, 636f, 404f)
                quadTo(572f, 340f, 480f, 340f)
                quadTo(388f, 340f, 324f, 404f)
                quadTo(260f, 468f, 260f, 560f)
                quadTo(260f, 652f, 324f, 716f)
                quadTo(388f, 780f, 480f, 780f)
                quadTo(572f, 780f, 636f, 716f)
                close()
                moveTo(480f, 560f)
                close()
            }
        }.build()
        return _Nutrition!!
    }

@Suppress("ObjectPropertyName")
private var _Nutrition: ImageVector? = null
