package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Home: ImageVector
    get() {
        if (_Home != null) {
            return _Home!!
        }
        _Home = ImageVector.Builder(
            name = "Home",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(459.68f, 135f, 479.84f, 135f)
                quadTo(500f, 135f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(590f, 840f)
                quadTo(577.25f, 840f, 568.63f, 831.37f)
                quadTo(560f, 822.75f, 560f, 810f)
                lineTo(560f, 590f)
                quadTo(560f, 577.25f, 551.38f, 568.62f)
                quadTo(542.75f, 560f, 530f, 560f)
                lineTo(430f, 560f)
                quadTo(417.25f, 560f, 408.63f, 568.62f)
                quadTo(400f, 577.25f, 400f, 590f)
                lineTo(400f, 810f)
                quadTo(400f, 822.75f, 391.38f, 831.37f)
                quadTo(382.75f, 840f, 370f, 840f)
                lineTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                close()
            }
        }.build()
        return _Home!!
    }

@Suppress("ObjectPropertyName")
private var _Home: ImageVector? = null
