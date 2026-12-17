package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Brightness7: ImageVector
    get() {
        if (_Brightness7 != null) {
            return _Brightness7!!
        }
        _Brightness7 = ImageVector.Builder(
            name = "Brightness7",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 931f)
                lineTo(346f, 800f)
                lineTo(160f, 800f)
                lineTo(160f, 614f)
                lineTo(26f, 480f)
                lineTo(160f, 346f)
                lineTo(160f, 160f)
                lineTo(346f, 160f)
                lineTo(481f, 26f)
                lineTo(614f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 346f)
                lineTo(934f, 480f)
                lineTo(800f, 614f)
                lineTo(800f, 800f)
                lineTo(614f, 800f)
                lineTo(481f, 931f)
                close()
                moveTo(619f, 616.95f)
                quadTo(676f, 559.89f, 676f, 478.95f)
                quadTo(676f, 398f, 618.95f, 341f)
                quadTo(561.89f, 284f, 480.95f, 284f)
                quadTo(400f, 284f, 343f, 341.05f)
                quadTo(286f, 398.11f, 286f, 479.05f)
                quadTo(286f, 560f, 343.05f, 617f)
                quadTo(400.11f, 674f, 481.05f, 674f)
                quadTo(562f, 674f, 619f, 616.95f)
                close()
                moveTo(385f, 575f)
                quadTo(346f, 536f, 346f, 479f)
                quadTo(346f, 422f, 385f, 383f)
                quadTo(424f, 344f, 481f, 344f)
                quadTo(538f, 344f, 577f, 383f)
                quadTo(616f, 422f, 616f, 479f)
                quadTo(616f, 536f, 577f, 575f)
                quadTo(538f, 614f, 481f, 614f)
                quadTo(424f, 614f, 385f, 575f)
                close()
            }
        }.build()
        return _Brightness7!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness7: ImageVector? = null
