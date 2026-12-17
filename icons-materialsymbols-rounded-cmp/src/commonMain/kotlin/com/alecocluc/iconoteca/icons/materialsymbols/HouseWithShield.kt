package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HouseWithShield: ImageVector
    get() {
        if (_HouseWithShield != null) {
            return _HouseWithShield!!
        }
        _HouseWithShield = ImageVector.Builder(
            name = "HouseWithShield",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 514f)
                quadTo(340f, 573f, 374.5f, 626.5f)
                quadTo(409f, 680f, 466f, 700f)
                quadTo(469.68f, 702f, 473f, 702.5f)
                quadTo(476.32f, 703f, 480f, 703f)
                quadTo(483.68f, 703f, 487f, 702.5f)
                quadTo(490.32f, 702f, 494f, 700f)
                quadTo(552.09f, 681.01f, 586.04f, 627.51f)
                quadTo(620f, 574f, 620f, 514f)
                lineTo(620f, 453f)
                quadTo(620f, 440.41f, 613.18f, 429.67f)
                quadTo(606.36f, 418.93f, 595f, 413f)
                lineTo(500f, 365f)
                quadTo(490.49f, 360f, 480.24f, 360f)
                quadTo(470f, 360f, 460f, 365f)
                lineTo(365f, 413f)
                quadTo(353.64f, 418.93f, 346.82f, 429.67f)
                quadTo(340f, 440.41f, 340f, 453f)
                lineTo(340f, 514f)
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
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _HouseWithShield!!
    }

@Suppress("ObjectPropertyName")
private var _HouseWithShield: ImageVector? = null
