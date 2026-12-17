package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Podium: ImageVector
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
                moveTo(469.5f, 219.5f)
                quadTo(449f, 240f, 420f, 240f)
                quadTo(407f, 240f, 395.5f, 235.5f)
                quadTo(384f, 231f, 374f, 223f)
                quadTo(347f, 239f, 329f, 264f)
                quadTo(311f, 289f, 310f, 320f)
                lineTo(840f, 320f)
                lineTo(800f, 600f)
                lineTo(694f, 600f)
                lineTo(722f, 410f)
                lineTo(238f, 410f)
                lineTo(266f, 600f)
                lineTo(160f, 600f)
                lineTo(120f, 320f)
                lineTo(250f, 320f)
                quadTo(251f, 271f, 278.5f, 231f)
                quadTo(306f, 191f, 350f, 168f)
                quadTo(351f, 139f, 371f, 119.5f)
                quadTo(391f, 100f, 420f, 100f)
                quadTo(449f, 100f, 469.5f, 120.5f)
                quadTo(490f, 141f, 490f, 170f)
                quadTo(490f, 199f, 469.5f, 219.5f)
                close()
                moveTo(347f, 810f)
                lineTo(613f, 810f)
                lineTo(646f, 470f)
                lineTo(314f, 470f)
                lineTo(347f, 810f)
                close()
            }
        }.build()
        return _Podium!!
    }

@Suppress("ObjectPropertyName")
private var _Podium: ImageVector? = null
