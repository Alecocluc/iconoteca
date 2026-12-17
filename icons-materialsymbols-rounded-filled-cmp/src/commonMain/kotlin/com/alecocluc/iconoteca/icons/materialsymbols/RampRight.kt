package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RampRight: ImageVector
    get() {
        if (_RampRight != null) {
            return _RampRight!!
        }
        _RampRight = ImageVector.Builder(
            name = "RampRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(456.5f, 831.5f)
                quadTo(448f, 823f, 448f, 810f)
                lineTo(448f, 573f)
                quadTo(419f, 613f, 375.5f, 651.5f)
                quadTo(332f, 690f, 278f, 722f)
                quadTo(265f, 730f, 251f, 729f)
                quadTo(237f, 728f, 227f, 718f)
                quadTo(218f, 709f, 222.5f, 696.5f)
                quadTo(227f, 684f, 239f, 676f)
                quadTo(346f, 608f, 397f, 541.5f)
                quadTo(448f, 475f, 448f, 380f)
                lineTo(448f, 234f)
                lineTo(379f, 303f)
                quadTo(370f, 312f, 358f, 312f)
                quadTo(346f, 312f, 337f, 303f)
                quadTo(328f, 294f, 328f, 282f)
                quadTo(328f, 270f, 337f, 261f)
                lineTo(457f, 141f)
                quadTo(462f, 136f, 467f, 134f)
                quadTo(472f, 132f, 478f, 132f)
                quadTo(484f, 132f, 489f, 134f)
                quadTo(494f, 136f, 499f, 141f)
                lineTo(619f, 261f)
                quadTo(628f, 270f, 628f, 282f)
                quadTo(628f, 294f, 619f, 303f)
                quadTo(610f, 312f, 598f, 312f)
                quadTo(586f, 312f, 577f, 303f)
                lineTo(508f, 234f)
                lineTo(508f, 810f)
                quadTo(508f, 823f, 499.5f, 831.5f)
                quadTo(491f, 840f, 478f, 840f)
                quadTo(465f, 840f, 456.5f, 831.5f)
                close()
            }
        }.build()
        return _RampRight!!
    }

@Suppress("ObjectPropertyName")
private var _RampRight: ImageVector? = null
