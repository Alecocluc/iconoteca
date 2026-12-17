package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoSound: ImageVector
    get() {
        if (_NoSound != null) {
            return _NoSound!!
        }
        _NoSound = ImageVector.Builder(
            name = "NoSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(611f, 637f)
                lineTo(568f, 594f)
                lineTo(682f, 481f)
                lineTo(568f, 368f)
                lineTo(611f, 325f)
                lineTo(724f, 439f)
                lineTo(837f, 325f)
                lineTo(880f, 368f)
                lineTo(766f, 481f)
                lineTo(880f, 594f)
                lineTo(837f, 637f)
                lineTo(724f, 523f)
                lineTo(611f, 637f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(280f, 360f)
                lineTo(480f, 160f)
                lineTo(480f, 800f)
                lineTo(280f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(420f, 312f)
                lineTo(307f, 420f)
                lineTo(180f, 420f)
                lineTo(180f, 540f)
                lineTo(307f, 540f)
                lineTo(420f, 649f)
                lineTo(420f, 312f)
                close()
                moveTo(311f, 479f)
                close()
            }
        }.build()
        return _NoSound!!
    }

@Suppress("ObjectPropertyName")
private var _NoSound: ImageVector? = null
