package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NightlightRound: ImageVector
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
                moveTo(12.01f, 12f)
                curveToRelative(0f, -3.57f, 2.2f, -6.62f, 5.31f, -7.87f)
                curveToRelative(0.89f, -0.36f, 0.75f, -1.69f, -0.19f, -1.9f)
                curveToRelative(-1.1f, -0.24f, -2.27f, -0.3f, -3.48f, -0.14f)
                curveToRelative(-4.51f, 0.6f, -8.12f, 4.31f, -8.59f, 8.83f)
                curveTo(4.44f, 16.93f, 9.13f, 22f, 15.01f, 22f)
                curveToRelative(0.73f, 0f, 1.43f, -0.08f, 2.12f, -0.23f)
                curveToRelative(0.95f, -0.21f, 1.1f, -1.53f, 0.2f, -1.9f)
                arcTo(8.46f, 8.46f, 0f, false, true, 12.01f, 12f)
                close()
            }
        }.build()
        return _NightlightRound!!
    }

@Suppress("ObjectPropertyName")
private var _NightlightRound: ImageVector? = null
