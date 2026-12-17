package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkPing: ImageVector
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
                moveTo(160f, 720f)
                lineTo(160f, 660f)
                lineTo(444f, 660f)
                lineTo(84f, 300f)
                lineTo(126f, 258f)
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
                lineTo(800f, 660f)
                lineTo(800f, 720f)
                lineTo(160f, 720f)
                close()
            }
        }.build()
        return _NetworkPing!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkPing: ImageVector? = null
