package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BowlFood: ImageVector
    get() {
        if (_BowlFood != null) {
            return _BowlFood!!
        }
        _BowlFood = ImageVector.Builder(
            name = "BowlFood",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 176f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                curveToRelative(0.5f, 0f, 1.1f, 0f, 1.6f, 0f)
                curveToRelative(7.4f, -36.5f, 39.7f, -64f, 78.4f, -64f)
                curveToRelative(15f, 0f, 29f, 4.1f, 40.9f, 11.2f)
                curveToRelative(13.3f, -25.7f, 40.1f, -43.2f, 71.1f, -43.2f)
                reflectiveCurveToRelative(57.8f, 17.6f, 71.1f, 43.2f)
                curveToRelative(12f, -7.1f, 26f, -11.2f, 40.9f, -11.2f)
                curveToRelative(38.7f, 0f, 71f, 27.5f, 78.4f, 64f)
                curveToRelative(0.5f, 0f, 1.1f, 0f, 1.6f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 11.7f, -3.1f, 22.6f, -8.6f, 32f)
                lineTo(8.6f, 208f)
                curveTo(3.1f, 198.6f, 0f, 187.7f, 0f, 176f)
                close()
                moveTo(0f, 283.4f)
                curveTo(0f, 268.3f, 12.3f, 256f, 27.4f, 256f)
                lineToRelative(457.1f, 0f)
                curveToRelative(15.1f, 0f, 27.4f, 12.3f, 27.4f, 27.4f)
                curveToRelative(0f, 70.5f, -44.4f, 130.7f, -106.7f, 154.1f)
                lineTo(403.5f, 452f)
                curveToRelative(-2f, 16f, -15.6f, 28f, -31.8f, 28f)
                lineToRelative(-231.5f, 0f)
                curveToRelative(-16.1f, 0f, -29.8f, -12f, -31.8f, -28f)
                lineToRelative(-1.8f, -14.4f)
                curveTo(44.4f, 414.1f, 0f, 353.9f, 0f, 283.4f)
                close()
            }
        }.build()
        return _BowlFood!!
    }

@Suppress("ObjectPropertyName")
private var _BowlFood: ImageVector? = null
