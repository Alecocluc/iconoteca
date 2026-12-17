package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Home: ImageVector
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
                moveTo(220f, 780f)
                lineTo(370f, 780f)
                lineTo(370f, 560f)
                quadTo(370f, 547.25f, 378.63f, 538.62f)
                quadTo(387.25f, 530f, 400f, 530f)
                lineTo(560f, 530f)
                quadTo(572.75f, 530f, 581.38f, 538.62f)
                quadTo(590f, 547.25f, 590f, 560f)
                lineTo(590f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 390f)
                lineTo(480f, 195f)
                lineTo(220f, 390f)
                lineTo(220f, 780f)
                close()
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
                lineTo(560f, 840f)
                quadTo(547.25f, 840f, 538.63f, 831.37f)
                quadTo(530f, 822.75f, 530f, 810f)
                lineTo(530f, 590f)
                lineTo(430f, 590f)
                lineTo(430f, 810f)
                quadTo(430f, 822.75f, 421.38f, 831.37f)
                quadTo(412.75f, 840f, 400f, 840f)
                lineTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                close()
                moveTo(480f, 487f)
                close()
            }
        }.build()
        return _Home!!
    }

@Suppress("ObjectPropertyName")
private var _Home: ImageVector? = null
