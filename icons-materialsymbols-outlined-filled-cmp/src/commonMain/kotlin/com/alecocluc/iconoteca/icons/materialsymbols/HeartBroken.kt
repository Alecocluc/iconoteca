package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeartBroken: ImageVector
    get() {
        if (_HeartBroken != null) {
            return _HeartBroken!!
        }
        _HeartBroken = ImageVector.Builder(
            name = "HeartBroken",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 876f)
                quadTo(346f, 740f, 266.5f, 657f)
                quadTo(187f, 574f, 145.5f, 519.5f)
                quadTo(104f, 465f, 92f, 426f)
                quadTo(80f, 387f, 80f, 340f)
                quadTo(80f, 248f, 144f, 184f)
                quadTo(208f, 120f, 300f, 120f)
                quadTo(345f, 120f, 387f, 136.5f)
                quadTo(429f, 153f, 462f, 184f)
                lineTo(400f, 400f)
                lineTo(521f, 400f)
                lineTo(475f, 783f)
                lineTo(602f, 360f)
                lineTo(480f, 360f)
                lineTo(551f, 148f)
                quadTo(576f, 134f, 603.5f, 127f)
                quadTo(631f, 120f, 660f, 120f)
                quadTo(752f, 120f, 816f, 184f)
                quadTo(880f, 248f, 880f, 340f)
                quadTo(880f, 386f, 868.5f, 424.5f)
                quadTo(857f, 463f, 816f, 518f)
                quadTo(775f, 573f, 696f, 656f)
                quadTo(617f, 739f, 481f, 876f)
                close()
            }
        }.build()
        return _HeartBroken!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken: ImageVector? = null
