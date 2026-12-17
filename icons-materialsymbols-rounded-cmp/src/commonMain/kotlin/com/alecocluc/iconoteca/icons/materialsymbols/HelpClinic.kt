package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HelpClinic: ImageVector
    get() {
        if (_HelpClinic != null) {
            return _HelpClinic!!
        }
        _HelpClinic = ImageVector.Builder(
            name = "HelpClinic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501.5f, 671.37f)
                quadTo(510f, 662.75f, 510f, 650f)
                lineTo(510f, 510f)
                quadTo(510f, 497.25f, 501.32f, 488.62f)
                quadTo(492.65f, 480f, 479.82f, 480f)
                quadTo(467f, 480f, 458.5f, 488.62f)
                quadTo(450f, 497.25f, 450f, 510f)
                lineTo(450f, 650f)
                quadTo(450f, 662.75f, 458.68f, 671.37f)
                quadTo(467.35f, 680f, 480.18f, 680f)
                quadTo(493f, 680f, 501.5f, 671.37f)
                close()
                moveTo(501.5f, 381.32f)
                quadTo(510f, 372.65f, 510f, 359.82f)
                quadTo(510f, 347f, 501.32f, 338.5f)
                quadTo(492.65f, 330f, 479.82f, 330f)
                quadTo(467f, 330f, 458.5f, 338.68f)
                quadTo(450f, 347.35f, 450f, 360.18f)
                quadTo(450f, 373f, 458.68f, 381.5f)
                quadTo(467.35f, 390f, 480.18f, 390f)
                quadTo(493f, 390f, 501.5f, 381.32f)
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
        return _HelpClinic!!
    }

@Suppress("ObjectPropertyName")
private var _HelpClinic: ImageVector? = null
