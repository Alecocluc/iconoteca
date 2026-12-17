package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ghost: ImageVector
    get() {
        if (_Ghost != null) {
            return _Ghost!!
        }
        _Ghost = ImageVector.Builder(
            name = "Ghost",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.1f, 467.1f)
                lineToRelative(-11.2f, 9f)
                curveTo(25.7f, 478.6f, 21.8f, 480f, 17.8f, 480f)
                curveTo(8f, 480f, 0f, 472f, 0f, 462.2f)
                lineTo(0f, 192f)
                curveTo(0f, 86f, 86f, 0f, 192f, 0f)
                reflectiveCurveTo(384f, 86f, 384f, 192f)
                lineToRelative(0f, 270.2f)
                curveToRelative(0f, 9.8f, -8f, 17.8f, -17.8f, 17.8f)
                curveToRelative(-4f, 0f, -7.9f, -1.4f, -11.1f, -3.9f)
                lineToRelative(-11.2f, -9f)
                curveToRelative(-13.4f, -10.7f, -32.8f, -9f, -44.1f, 3.9f)
                lineTo(269.3f, 506f)
                curveToRelative(-3.3f, 3.8f, -8.2f, 6f, -13.3f, 6f)
                reflectiveCurveToRelative(-9.9f, -2.2f, -13.3f, -6f)
                lineToRelative(-26.6f, -30.5f)
                curveToRelative(-12.7f, -14.6f, -35.4f, -14.6f, -48.2f, 0f)
                lineTo(141.3f, 506f)
                curveToRelative(-3.3f, 3.8f, -8.2f, 6f, -13.3f, 6f)
                reflectiveCurveToRelative(-9.9f, -2.2f, -13.3f, -6f)
                lineTo(84.2f, 471f)
                curveToRelative(-11.3f, -12.9f, -30.7f, -14.6f, -44.1f, -3.9f)
                close()
                moveTo(160f, 192f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(96f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Ghost!!
    }

@Suppress("ObjectPropertyName")
private var _Ghost: ImageVector? = null
