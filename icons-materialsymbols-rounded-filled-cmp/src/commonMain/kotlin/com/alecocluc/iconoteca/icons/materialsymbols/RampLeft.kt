package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RampLeft: ImageVector
    get() {
        if (_RampLeft != null) {
            return _RampLeft!!
        }
        _RampLeft = ImageVector.Builder(
            name = "RampLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 810f)
                lineTo(452f, 234f)
                lineTo(383f, 303f)
                quadTo(374f, 312f, 362f, 312f)
                quadTo(350f, 312f, 341f, 303f)
                quadTo(332f, 294f, 332f, 282f)
                quadTo(332f, 270f, 341f, 261f)
                lineTo(461f, 141f)
                quadTo(466f, 136f, 471f, 134f)
                quadTo(476f, 132f, 482f, 132f)
                quadTo(488f, 132f, 493f, 134f)
                quadTo(498f, 136f, 503f, 141f)
                lineTo(623f, 261f)
                quadTo(632f, 270f, 632f, 282f)
                quadTo(632f, 294f, 623f, 303f)
                quadTo(614f, 312f, 602f, 312f)
                quadTo(590f, 312f, 581f, 303f)
                lineTo(512f, 234f)
                lineTo(512f, 380f)
                quadTo(512f, 475f, 563f, 541.5f)
                quadTo(614f, 608f, 721f, 676f)
                quadTo(733f, 684f, 737.5f, 696.5f)
                quadTo(742f, 709f, 733f, 718f)
                quadTo(723f, 728f, 709f, 729f)
                quadTo(695f, 730f, 682f, 722f)
                quadTo(628f, 690f, 584.5f, 651.5f)
                quadTo(541f, 613f, 512f, 573f)
                lineTo(512f, 810f)
                quadTo(512f, 823f, 503.5f, 831.5f)
                quadTo(495f, 840f, 482f, 840f)
                quadTo(469f, 840f, 460.5f, 831.5f)
                quadTo(452f, 823f, 452f, 810f)
                close()
            }
        }.build()
        return _RampLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RampLeft: ImageVector? = null
