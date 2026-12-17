package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WaterPh: ImageVector
    get() {
        if (_WaterPh != null) {
            return _WaterPh!!
        }
        _WaterPh = ImageVector.Builder(
            name = "WaterPh",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 880f)
                lineTo(440f, 640f)
                lineTo(592f, 640f)
                quadTo(612f, 640f, 626f, 654f)
                quadTo(640f, 668f, 640f, 688f)
                lineTo(640f, 752f)
                quadTo(640f, 772f, 626f, 786f)
                quadTo(612f, 800f, 592f, 800f)
                lineTo(488f, 800f)
                lineTo(488f, 880f)
                lineTo(440f, 880f)
                close()
                moveTo(678f, 880f)
                lineTo(678f, 640f)
                lineTo(726f, 640f)
                lineTo(726f, 729f)
                lineTo(834f, 729f)
                lineTo(834f, 640f)
                lineTo(882f, 640f)
                lineTo(882f, 880f)
                lineTo(834f, 880f)
                lineTo(834f, 777f)
                lineTo(726f, 777f)
                lineTo(726f, 880f)
                lineTo(678f, 880f)
                close()
                moveTo(488f, 752f)
                lineTo(592f, 752f)
                lineTo(592f, 688f)
                lineTo(488f, 688f)
                lineTo(488f, 752f)
                close()
                moveTo(380f, 879f)
                quadTo(250f, 871f, 165f, 779f)
                quadTo(80f, 687f, 80f, 552f)
                quadTo(80f, 452f, 159.5f, 334.5f)
                quadTo(239f, 217f, 400f, 80f)
                quadTo(561f, 217f, 640.5f, 334.5f)
                quadTo(720f, 452f, 720f, 552f)
                lineTo(720f, 566f)
                quadTo(720f, 573f, 719f, 580f)
                lineTo(440f, 580f)
                quadTo(415f, 580f, 397.5f, 597.5f)
                quadTo(380f, 615f, 380f, 640f)
                lineTo(380f, 879f)
                close()
            }
        }.build()
        return _WaterPh!!
    }

@Suppress("ObjectPropertyName")
private var _WaterPh: ImageVector? = null
