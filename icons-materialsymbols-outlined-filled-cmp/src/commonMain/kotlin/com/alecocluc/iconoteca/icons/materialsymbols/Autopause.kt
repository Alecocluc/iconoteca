package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Autopause: ImageVector
    get() {
        if (_Autopause != null) {
            return _Autopause!!
        }
        _Autopause = ImageVector.Builder(
            name = "Autopause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 600f)
                lineTo(370f, 360f)
                lineTo(430f, 360f)
                lineTo(430f, 600f)
                lineTo(370f, 600f)
                close()
                moveTo(530f, 600f)
                lineTo(530f, 360f)
                lineTo(590f, 360f)
                lineTo(590f, 600f)
                lineTo(530f, 600f)
                close()
                moveTo(487f, 920f)
                quadTo(366f, 920f, 266f, 863.5f)
                quadTo(166f, 807f, 100f, 703f)
                lineTo(100f, 839f)
                lineTo(40f, 839f)
                lineTo(40f, 600f)
                lineTo(278f, 600f)
                lineTo(278f, 660f)
                lineTo(144f, 660f)
                quadTo(201f, 755f, 291f, 807.5f)
                quadTo(381f, 860f, 487f, 860f)
                quadTo(608f, 860f, 705f, 789.5f)
                quadTo(802f, 719f, 840f, 604f)
                lineTo(899f, 617f)
                quadTo(856f, 753f, 742.5f, 836.5f)
                quadTo(629f, 920f, 487f, 920f)
                close()
                moveTo(42f, 440f)
                quadTo(49f, 372f, 74f, 311.5f)
                quadTo(99f, 251f, 142f, 199f)
                lineTo(185f, 242f)
                quadTo(150f, 287f, 129f, 337f)
                quadTo(108f, 387f, 102f, 440f)
                lineTo(42f, 440f)
                close()
                moveTo(241f, 186f)
                lineTo(199f, 142f)
                quadTo(253f, 98f, 314f, 73f)
                quadTo(375f, 48f, 442f, 42f)
                lineTo(442f, 102f)
                quadTo(390f, 107f, 341f, 127.5f)
                quadTo(292f, 148f, 241f, 186f)
                close()
                moveTo(719f, 186f)
                quadTo(674f, 150f, 624f, 128.5f)
                quadTo(574f, 107f, 520f, 102f)
                lineTo(520f, 42f)
                quadTo(588f, 48f, 648.5f, 73f)
                quadTo(709f, 98f, 761f, 142f)
                lineTo(719f, 186f)
                close()
                moveTo(858f, 440f)
                quadTo(853f, 389f, 830f, 337f)
                quadTo(807f, 285f, 771f, 240f)
                lineTo(813f, 196f)
                quadTo(859f, 250f, 886f, 312.5f)
                quadTo(913f, 375f, 918f, 440f)
                lineTo(858f, 440f)
                close()
            }
        }.build()
        return _Autopause!!
    }

@Suppress("ObjectPropertyName")
private var _Autopause: ImageVector? = null
