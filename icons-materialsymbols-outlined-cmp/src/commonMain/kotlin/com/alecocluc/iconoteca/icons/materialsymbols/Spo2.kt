package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Spo2: ImageVector
    get() {
        if (_Spo2 != null) {
            return _Spo2!!
        }
        _Spo2 = ImageVector.Builder(
            name = "Spo2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(486f, 794f)
                quadTo(472f, 794f, 462f, 784f)
                quadTo(452f, 774f, 452f, 760f)
                lineTo(452f, 600f)
                quadTo(452f, 586f, 462f, 576f)
                quadTo(472f, 566f, 486f, 566f)
                lineTo(586f, 566f)
                quadTo(600f, 566f, 610f, 576f)
                quadTo(620f, 586f, 620f, 600f)
                lineTo(620f, 760f)
                quadTo(620f, 774f, 610f, 784f)
                quadTo(600f, 794f, 586f, 794f)
                lineTo(486f, 794f)
                close()
                moveTo(500f, 746f)
                lineTo(572f, 746f)
                lineTo(572f, 614f)
                lineTo(500f, 614f)
                lineTo(500f, 746f)
                close()
                moveTo(680f, 880f)
                lineTo(680f, 770f)
                quadTo(680f, 755f, 689.5f, 745.5f)
                quadTo(699f, 736f, 714f, 736f)
                lineTo(812f, 736f)
                lineTo(812f, 688f)
                lineTo(680f, 688f)
                lineTo(680f, 640f)
                lineTo(826f, 640f)
                quadTo(841f, 640f, 850.5f, 649.5f)
                quadTo(860f, 659f, 860f, 674f)
                lineTo(860f, 750f)
                quadTo(860f, 765f, 850.5f, 774.5f)
                quadTo(841f, 784f, 826f, 784f)
                lineTo(728f, 784f)
                lineTo(728f, 832f)
                lineTo(860f, 832f)
                lineTo(860f, 880f)
                lineTo(680f, 880f)
                close()
                moveTo(380f, 879f)
                quadTo(249f, 871f, 164.5f, 778.5f)
                quadTo(80f, 686f, 80f, 552f)
                quadTo(80f, 452f, 159.5f, 334.5f)
                quadTo(239f, 217f, 400f, 80f)
                quadTo(534f, 194f, 614.5f, 300f)
                quadTo(695f, 406f, 714f, 494f)
                lineTo(652f, 494f)
                quadTo(633f, 423f, 568f, 336.5f)
                quadTo(503f, 250f, 400f, 160f)
                quadTo(273f, 272f, 206.5f, 372.5f)
                quadTo(140f, 473f, 140f, 552f)
                quadTo(140f, 661f, 207.5f, 736f)
                quadTo(275f, 811f, 380f, 819f)
                lineTo(380f, 879f)
                close()
                moveTo(396f, 552f)
                close()
            }
        }.build()
        return _Spo2!!
    }

@Suppress("ObjectPropertyName")
private var _Spo2: ImageVector? = null
