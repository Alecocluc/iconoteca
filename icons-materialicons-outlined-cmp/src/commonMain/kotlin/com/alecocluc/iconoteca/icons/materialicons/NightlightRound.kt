package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NightlightRound: ImageVector
    get() {
        if (_NightlightRound != null) {
            return _NightlightRound!!
        }
        _NightlightRound = ImageVector.Builder(
            name = "NightlightRound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 22f)
                curveToRelative(1.05f, 0f, 2.05f, -0.16f, 3f, -0.46f)
                curveToRelative(-4.06f, -1.27f, -7f, -5.06f, -7f, -9.54f)
                reflectiveCurveToRelative(2.94f, -8.27f, 7f, -9.54f)
                curveToRelative(-0.95f, -0.3f, -1.95f, -0.46f, -3f, -0.46f)
                curveToRelative(-5.52f, 0f, -10f, 4.48f, -10f, 10f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                close()
            }
        }.build()
        return _NightlightRound!!
    }

@Suppress("ObjectPropertyName")
private var _NightlightRound: ImageVector? = null
