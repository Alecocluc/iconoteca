package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SignalWifiOff: ImageVector
    get() {
        if (_SignalWifiOff != null) {
            return _SignalWifiOff!!
        }
        _SignalWifiOff = ImageVector.Builder(
            name = "SignalWifiOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(703f, 617f)
                lineTo(662f, 576f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(440f, 220f, 401.5f, 225f)
                quadTo(363f, 230f, 326f, 241f)
                lineTo(277f, 192f)
                quadTo(326f, 176f, 376.5f, 168f)
                quadTo(427f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(703f, 617f)
                close()
                moveTo(480f, 758f)
                lineTo(576f, 662f)
                lineTo(204f, 290f)
                quadTo(174f, 306f, 145f, 325f)
                quadTo(116f, 344f, 88f, 366f)
                lineTo(480f, 758f)
                close()
                moveTo(837f, 923f)
                lineTo(617f, 703f)
                lineTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(36f, 325f, 75.5f, 296f)
                quadTo(115f, 267f, 158f, 244f)
                lineTo(37f, 123f)
                lineTo(80f, 80f)
                lineTo(880f, 880f)
                lineTo(837f, 923f)
                close()
                moveTo(494f, 408f)
                close()
                moveTo(390f, 476f)
                close()
            }
        }.build()
        return _SignalWifiOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiOff: ImageVector? = null
