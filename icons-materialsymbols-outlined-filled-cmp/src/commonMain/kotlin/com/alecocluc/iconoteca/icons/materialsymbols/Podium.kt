package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Podium: ImageVector
    get() {
        if (_Podium != null) {
            return _Podium!!
        }
        _Podium = ImageVector.Builder(
            name = "Podium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 600f)
                lineTo(120f, 320f)
                lineTo(250f, 320f)
                quadTo(251f, 271f, 278.5f, 231f)
                quadTo(306f, 191f, 350f, 168f)
                quadTo(351f, 139f, 371f, 119.5f)
                quadTo(391f, 100f, 420f, 100f)
                quadTo(449f, 100f, 469.5f, 120.5f)
                quadTo(490f, 141f, 490f, 170f)
                quadTo(490f, 199f, 469.5f, 219.5f)
                quadTo(449f, 240f, 420f, 240f)
                quadTo(407f, 240f, 395.5f, 235.5f)
                quadTo(384f, 231f, 374f, 223f)
                quadTo(347f, 239f, 329f, 264f)
                quadTo(311f, 289f, 310f, 320f)
                lineTo(840f, 320f)
                lineTo(800f, 600f)
                lineTo(694f, 600f)
                lineTo(702f, 540f)
                quadTo(706f, 477f, 679.5f, 443.5f)
                quadTo(653f, 410f, 613f, 410f)
                lineTo(347f, 410f)
                quadTo(307f, 410f, 280.5f, 443.5f)
                quadTo(254f, 477f, 258f, 540f)
                lineTo(266f, 600f)
                lineTo(160f, 600f)
                close()
                moveTo(347f, 810f)
                lineTo(317f, 503f)
                quadTo(316f, 489f, 324.5f, 479.5f)
                quadTo(333f, 470f, 347f, 470f)
                lineTo(613f, 470f)
                quadTo(626f, 470f, 635.5f, 480f)
                quadTo(645f, 490f, 643f, 503f)
                lineTo(613f, 810f)
                lineTo(347f, 810f)
                close()
            }
        }.build()
        return _Podium!!
    }

@Suppress("ObjectPropertyName")
private var _Podium: ImageVector? = null
