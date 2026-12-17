package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HelpClinic: ImageVector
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
                moveTo(450f, 680f)
                lineTo(510f, 680f)
                lineTo(510f, 480f)
                lineTo(450f, 480f)
                lineTo(450f, 680f)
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
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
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
