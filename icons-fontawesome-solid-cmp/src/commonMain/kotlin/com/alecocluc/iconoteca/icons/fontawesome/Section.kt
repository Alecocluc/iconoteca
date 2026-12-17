package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Section: ImageVector
    get() {
        if (_Section != null) {
            return _Section!!
        }
        _Section = ImageVector.Builder(
            name = "Section",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 0f)
                curveTo(49.2f, 0f, 0f, 49.2f, 0f, 110f)
                curveTo(0f, 133.7f, 7.6f, 155.8f, 20.5f, 174f)
                curveTo(7.6f, 192f, 0f, 214.1f, 0f, 238f)
                curveTo(0f, 291.7f, 38.9f, 337.6f, 91.9f, 346.4f)
                lineToRelative(61.7f, 10.3f)
                curveToRelative(22.2f, 3.7f, 38.4f, 22.9f, 38.4f, 45.3f)
                curveToRelative(0f, 25.4f, -20.6f, 46f, -46f, 46f)
                lineToRelative(-98f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(98f, 0f)
                curveToRelative(60.7f, 0f, 110f, -49.2f, 110f, -110f)
                curveToRelative(0f, -23.7f, -7.6f, -45.9f, -20.5f, -64f)
                curveToRelative(12.9f, -18f, 20.5f, -40.1f, 20.5f, -64f)
                curveToRelative(0f, -53.8f, -38.9f, -99.6f, -91.9f, -108.5f)
                lineToRelative(-61.7f, -10.3f)
                curveTo(80.2f, 151.6f, 64f, 132.4f, 64f, 110f)
                curveTo(64f, 84.6f, 84.6f, 64f, 110f, 64f)
                lineToRelative(98f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveTo(225.7f, 0f, 208f, 0f)
                lineTo(110f, 0f)
                close()
                moveToRelative(74.7f, 299.1f)
                curveToRelative(-6.5f, -2.4f, -13.4f, -4.3f, -20.5f, -5.5f)
                lineToRelative(-61.7f, -10.3f)
                curveToRelative(-22.2f, -3.7f, -38.4f, -22.9f, -38.4f, -45.3f)
                curveToRelative(0f, -9.2f, 2.7f, -17.8f, 7.4f, -25f)
                curveToRelative(6.5f, 2.4f, 13.4f, 4.3f, 20.5f, 5.5f)
                lineToRelative(61.7f, 10.3f)
                curveToRelative(22.2f, 3.7f, 38.4f, 22.9f, 38.4f, 45.3f)
                curveToRelative(0f, 9.2f, -2.7f, 17.8f, -7.4f, 25f)
                close()
            }
        }.build()
        return _Section!!
    }

@Suppress("ObjectPropertyName")
private var _Section: ImageVector? = null
