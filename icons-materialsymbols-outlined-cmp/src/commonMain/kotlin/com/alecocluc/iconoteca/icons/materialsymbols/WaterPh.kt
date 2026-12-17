package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WaterPh: ImageVector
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
                moveTo(380f, 879f)
                quadTo(250f, 871f, 165f, 779f)
                quadTo(80f, 687f, 80f, 552f)
                quadTo(80f, 452f, 159.5f, 334.5f)
                quadTo(239f, 217f, 400f, 80f)
                quadTo(561f, 217f, 640.5f, 334.5f)
                quadTo(720f, 452f, 720f, 552f)
                lineTo(720f, 566f)
                quadTo(720f, 573f, 719f, 580f)
                lineTo(659f, 580f)
                quadTo(660f, 573f, 660f, 566f)
                lineTo(660f, 552f)
                quadTo(660f, 473f, 593.5f, 372.5f)
                quadTo(527f, 272f, 400f, 160f)
                quadTo(273f, 272f, 206.5f, 372.5f)
                quadTo(140f, 473f, 140f, 552f)
                quadTo(140f, 660.76f, 208f, 735.88f)
                quadTo(276f, 811f, 380f, 819f)
                lineTo(380f, 879f)
                close()
                moveTo(400f, 490f)
                close()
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
            }
        }.build()
        return _WaterPh!!
    }

@Suppress("ObjectPropertyName")
private var _WaterPh: ImageVector? = null
