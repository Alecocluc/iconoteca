package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquareShareNodes: ImageVector
    get() {
        if (_SquareShareNodes != null) {
            return _SquareShareNodes!!
        }
        _SquareShareNodes = ImageVector.Builder(
            name = "SquareShareNodes",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(368f, 160f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                curveToRelative(-15.4f, 0f, -29.5f, -5.4f, -40.6f, -14.5f)
                lineToRelative(-85.3f, 46.5f)
                lineToRelative(85.3f, 46.5f)
                curveToRelative(11f, -9.1f, 25.2f, -14.5f, 40.6f, -14.5f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                reflectiveCurveToRelative(-64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -2.5f, 0.1f, -4.9f, 0.4f, -7.3f)
                lineTo(158.5f, 300f)
                curveToRelative(-11.7f, 12.3f, -28.2f, 20f, -46.5f, 20f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                curveToRelative(18.3f, 0f, 34.8f, 7.7f, 46.5f, 20f)
                lineToRelative(81.9f, -44.7f)
                curveToRelative(-0.3f, -2.4f, -0.4f, -4.9f, -0.4f, -7.3f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                reflectiveCurveToRelative(64f, 28.7f, 64f, 64f)
                close()
            }
        }.build()
        return _SquareShareNodes!!
    }

@Suppress("ObjectPropertyName")
private var _SquareShareNodes: ImageVector? = null
