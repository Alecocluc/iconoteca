package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocationHome: ImageVector
    get() {
        if (_LocationHome != null) {
            return _LocationHome!!
        }
        _LocationHome = ImageVector.Builder(
            name = "LocationHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(558f, 557.88f)
                quadTo(590f, 525.76f, 590f, 479.88f)
                quadTo(590f, 434f, 557.88f, 402f)
                quadTo(525.76f, 370f, 479.88f, 370f)
                quadTo(434f, 370f, 402f, 402.12f)
                quadTo(370f, 434.24f, 370f, 480.12f)
                quadTo(370f, 526f, 402.12f, 558f)
                quadTo(434.24f, 590f, 480.12f, 590f)
                quadTo(526f, 590f, 558f, 557.88f)
                close()
                moveTo(479f, 650f)
                quadTo(414.4f, 650f, 353.7f, 671f)
                quadTo(293f, 692f, 242f, 732f)
                quadTo(231f, 739.68f, 225.5f, 752.84f)
                quadTo(220f, 766f, 220f, 780f)
                lineTo(732f, 780f)
                quadTo(732f, 766f, 730f, 753f)
                quadTo(728f, 740f, 718f, 732f)
                quadTo(666f, 692f, 605.5f, 671f)
                quadTo(545f, 650f, 479f, 650f)
                close()
                moveTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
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
                lineTo(220f, 840f)
                close()
            }
        }.build()
        return _LocationHome!!
    }

@Suppress("ObjectPropertyName")
private var _LocationHome: ImageVector? = null
