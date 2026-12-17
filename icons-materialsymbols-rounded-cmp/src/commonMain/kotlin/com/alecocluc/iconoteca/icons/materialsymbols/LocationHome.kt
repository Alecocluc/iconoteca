package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocationHome: ImageVector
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
                moveTo(516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(459.68f, 135f, 479.84f, 135f)
                quadTo(500f, 135f, 516f, 147f)
                close()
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
                moveTo(444.5f, 515.68f)
                quadTo(430f, 501.35f, 430f, 480.18f)
                quadTo(430f, 459f, 444.32f, 444.5f)
                quadTo(458.65f, 430f, 479.82f, 430f)
                quadTo(501f, 430f, 515.5f, 444.32f)
                quadTo(530f, 458.65f, 530f, 479.82f)
                quadTo(530f, 501f, 515.68f, 515.5f)
                quadTo(501.35f, 530f, 480.18f, 530f)
                quadTo(459f, 530f, 444.5f, 515.68f)
                close()
                moveTo(479f, 710f)
                quadTo(424f, 710f, 372.5f, 728f)
                quadTo(321f, 746f, 278f, 780f)
                lineTo(681f, 780f)
                quadTo(637f, 746f, 585.5f, 728f)
                quadTo(534f, 710f, 479f, 710f)
                close()
                moveTo(220f, 386f)
                lineTo(220f, 751f)
                quadTo(274f, 703f, 340.52f, 676.5f)
                quadTo(407.03f, 650f, 479f, 650f)
                quadTo(551.67f, 650f, 618.84f, 677f)
                quadTo(686f, 704f, 740f, 752f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LocationHome!!
    }

@Suppress("ObjectPropertyName")
private var _LocationHome: ImageVector? = null
