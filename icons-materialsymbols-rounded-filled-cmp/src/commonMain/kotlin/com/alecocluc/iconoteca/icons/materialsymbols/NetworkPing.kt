package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NetworkPing: ImageVector
    get() {
        if (_NetworkPing != null) {
            return _NetworkPing!!
        }
        _NetworkPing = ImageVector.Builder(
            name = "NetworkPing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 720f)
                quadTo(177f, 720f, 168.5f, 711.5f)
                quadTo(160f, 703f, 160f, 690f)
                quadTo(160f, 677f, 168.5f, 668.5f)
                quadTo(177f, 660f, 190f, 660f)
                lineTo(444f, 660f)
                lineTo(105f, 321f)
                quadTo(96f, 312f, 96f, 300f)
                quadTo(96f, 288f, 105f, 279f)
                quadTo(114f, 270f, 126f, 270f)
                quadTo(138f, 270f, 147f, 279f)
                lineTo(479f, 611f)
                lineTo(713f, 378f)
                quadTo(707f, 367f, 703.5f, 354.5f)
                quadTo(700f, 342f, 700f, 330f)
                quadTo(700f, 292f, 726f, 266f)
                quadTo(752f, 240f, 790f, 240f)
                quadTo(828f, 240f, 854f, 266f)
                quadTo(880f, 292f, 880f, 330f)
                quadTo(880f, 368f, 854f, 394f)
                quadTo(828f, 420f, 790f, 420f)
                quadTo(782f, 420f, 775.5f, 419f)
                quadTo(769f, 418f, 761f, 415f)
                lineTo(516f, 660f)
                lineTo(770f, 660f)
                quadTo(783f, 660f, 791.5f, 668.5f)
                quadTo(800f, 677f, 800f, 690f)
                quadTo(800f, 703f, 791.5f, 711.5f)
                quadTo(783f, 720f, 770f, 720f)
                lineTo(190f, 720f)
                close()
            }
        }.build()
        return _NetworkPing!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkPing: ImageVector? = null
