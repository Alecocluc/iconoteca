package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HomeHealth: ImageVector
    get() {
        if (_HomeHealth != null) {
            return _HomeHealth!!
        }
        _HomeHealth = ImageVector.Builder(
            name = "HomeHealth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 570f)
                lineTo(430f, 620f)
                quadTo(430f, 640.83f, 444.62f, 655.42f)
                quadTo(459.24f, 670f, 480.12f, 670f)
                quadTo(501f, 670f, 515.5f, 655.42f)
                quadTo(530f, 640.83f, 530f, 620f)
                lineTo(530f, 570f)
                lineTo(580f, 570f)
                quadTo(600.83f, 570f, 615.42f, 555.38f)
                quadTo(630f, 540.76f, 630f, 519.88f)
                quadTo(630f, 499f, 615.42f, 484.5f)
                quadTo(600.83f, 470f, 580f, 470f)
                lineTo(530f, 470f)
                lineTo(530f, 420f)
                quadTo(530f, 399.17f, 515.38f, 384.58f)
                quadTo(500.76f, 370f, 479.88f, 370f)
                quadTo(459f, 370f, 444.5f, 384.58f)
                quadTo(430f, 399.17f, 430f, 420f)
                lineTo(430f, 470f)
                lineTo(380f, 470f)
                quadTo(359.17f, 470f, 344.58f, 484.62f)
                quadTo(330f, 499.24f, 330f, 520.12f)
                quadTo(330f, 541f, 344.58f, 555.5f)
                quadTo(359.17f, 570f, 380f, 570f)
                lineTo(430f, 570f)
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
        return _HomeHealth!!
    }

@Suppress("ObjectPropertyName")
private var _HomeHealth: ImageVector? = null
