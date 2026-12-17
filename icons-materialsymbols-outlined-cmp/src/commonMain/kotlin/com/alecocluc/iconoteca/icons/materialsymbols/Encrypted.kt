package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Encrypted: ImageVector
    get() {
        if (_Encrypted != null) {
            return _Encrypted!!
        }
        _Encrypted = ImageVector.Builder(
            name = "Encrypted",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(429f, 600f)
                lineTo(531f, 600f)
                lineTo(506f, 455f)
                quadTo(526f, 446f, 538f, 428.5f)
                quadTo(550f, 411f, 550f, 390f)
                quadTo(550f, 361f, 529.5f, 340.5f)
                quadTo(509f, 320f, 480f, 320f)
                quadTo(451f, 320f, 430.5f, 340.5f)
                quadTo(410f, 361f, 410f, 390f)
                quadTo(410f, 411f, 422f, 428.5f)
                quadTo(434f, 446f, 454f, 455f)
                lineTo(429f, 600f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Encrypted!!
    }

@Suppress("ObjectPropertyName")
private var _Encrypted: ImageVector? = null
