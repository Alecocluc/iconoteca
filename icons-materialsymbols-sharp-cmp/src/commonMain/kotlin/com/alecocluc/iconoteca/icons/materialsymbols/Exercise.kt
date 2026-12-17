package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Exercise: ImageVector
    get() {
        if (_Exercise != null) {
            return _Exercise!!
        }
        _Exercise = ImageVector.Builder(
            name = "Exercise",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(826f, 375f)
                lineTo(784f, 333f)
                lineTo(829f, 288f)
                lineTo(672f, 131f)
                lineTo(627f, 176f)
                lineTo(584f, 133f)
                lineTo(670f, 45f)
                lineTo(914f, 289f)
                lineTo(826f, 375f)
                close()
                moveTo(48f, 670f)
                lineTo(134f, 584f)
                lineTo(177f, 626f)
                lineTo(132f, 671f)
                lineTo(289f, 828f)
                lineTo(334f, 783f)
                lineTo(376f, 826f)
                lineTo(290f, 912f)
                lineTo(48f, 670f)
                close()
                moveTo(743f, 548f)
                lineTo(828f, 463f)
                lineTo(497f, 132f)
                lineTo(412f, 217f)
                lineTo(743f, 548f)
                close()
                moveTo(463f, 828f)
                lineTo(549f, 742f)
                lineTo(218f, 411f)
                lineTo(132f, 497f)
                lineTo(463f, 828f)
                close()
                moveTo(472f, 580f)
                lineTo(581f, 471f)
                lineTo(489f, 379f)
                lineTo(380f, 488f)
                lineTo(472f, 580f)
                close()
                moveTo(634f, 743f)
                lineTo(463f, 912f)
                lineTo(48f, 497f)
                lineTo(217f, 326f)
                lineTo(337f, 446f)
                lineTo(447f, 336f)
                lineTo(328f, 217f)
                lineTo(497f, 46f)
                lineTo(914f, 463f)
                lineTo(743f, 632f)
                lineTo(624f, 513f)
                lineTo(514f, 623f)
                lineTo(634f, 743f)
                close()
            }
        }.build()
        return _Exercise!!
    }

@Suppress("ObjectPropertyName")
private var _Exercise: ImageVector? = null
