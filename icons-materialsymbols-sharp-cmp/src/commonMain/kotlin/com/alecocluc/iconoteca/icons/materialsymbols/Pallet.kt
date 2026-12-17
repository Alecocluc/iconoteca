package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Pallet: ImageVector
    get() {
        if (_Pallet != null) {
            return _Pallet!!
        }
        _Pallet = ImageVector.Builder(
            name = "Pallet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 800f)
                lineTo(880f, 800f)
                lineTo(880f, 880f)
                lineTo(800f, 880f)
                lineTo(800f, 840f)
                lineTo(520f, 840f)
                lineTo(520f, 880f)
                lineTo(440f, 880f)
                lineTo(440f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(200f, 640f)
                lineTo(200f, 80f)
                lineTo(760f, 80f)
                lineTo(760f, 640f)
                lineTo(200f, 640f)
                close()
                moveTo(240f, 600f)
                lineTo(720f, 600f)
                lineTo(720f, 120f)
                lineTo(240f, 120f)
                lineTo(240f, 600f)
                close()
                moveTo(360f, 300f)
                lineTo(600f, 300f)
                lineTo(600f, 260f)
                lineTo(360f, 260f)
                lineTo(360f, 300f)
                close()
                moveTo(240f, 600f)
                lineTo(240f, 120f)
                lineTo(240f, 600f)
                close()
            }
        }.build()
        return _Pallet!!
    }

@Suppress("ObjectPropertyName")
private var _Pallet: ImageVector? = null
