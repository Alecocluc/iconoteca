package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RollerShades: ImageVector
    get() {
        if (_RollerShades != null) {
            return _RollerShades!!
        }
        _RollerShades = ImageVector.Builder(
            name = "RollerShades",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(220f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 450f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 598f)
                quadTo(524f, 606f, 532f, 619.75f)
                quadTo(540f, 633.5f, 540f, 650f)
                quadTo(540f, 674.86f, 522.4f, 692.43f)
                quadTo(504.8f, 710f, 479.9f, 710f)
                quadTo(455f, 710f, 437.5f, 692.43f)
                quadTo(420f, 674.86f, 420f, 650f)
                quadTo(420f, 633.15f, 428f, 619.57f)
                quadTo(436f, 606f, 450f, 598f)
                lineTo(450f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 780f)
                close()
                moveTo(220f, 180f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                close()
            }
        }.build()
        return _RollerShades!!
    }

@Suppress("ObjectPropertyName")
private var _RollerShades: ImageVector? = null
