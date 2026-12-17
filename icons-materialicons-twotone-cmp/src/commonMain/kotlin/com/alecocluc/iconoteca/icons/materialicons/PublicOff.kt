package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PublicOff: ImageVector
    get() {
        if (_PublicOff != null) {
            return _PublicOff!!
        }
        _PublicOff = ImageVector.Builder(
            name = "PublicOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(11f, 8.17f)
                lineToRelative(7.88f, 7.88f)
                arcTo(7.842f, 7.842f, 0f, false, false, 20f, 12f)
                curveToRelative(0f, -3.35f, -2.07f, -6.22f, -5f, -7.41f)
                verticalLineTo(5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.17f)
                close()
                moveTo(11f, 18f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-1f)
                lineToRelative(-4.79f, -4.79f)
                curveTo(4.08f, 10.79f, 4f, 11.38f, 4f, 12f)
                curveToRelative(0f, 4.08f, 3.05f, 7.44f, 7f, 7.93f)
                verticalLineTo(18f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8.17f)
                lineTo(6.49f, 3.66f)
                arcTo(9.91f, 9.91f, 0f, false, true, 12f, 2f)
                curveToRelative(5.52f, 0f, 10f, 4.48f, 10f, 10f)
                curveToRelative(0f, 2.04f, -0.61f, 3.93f, -1.66f, 5.51f)
                lineToRelative(-1.46f, -1.46f)
                arcTo(7.842f, 7.842f, 0f, false, false, 20f, 12f)
                curveToRelative(0f, -3.35f, -2.07f, -6.22f, -5f, -7.41f)
                verticalLineTo(5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.17f)
                close()
                moveToRelative(10.19f, 13.02f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-2.27f, -2.27f)
                arcTo(9.839f, 9.839f, 0f, false, true, 12f, 22f)
                curveTo(6.48f, 22f, 2f, 17.52f, 2f, 12f)
                curveToRelative(0f, -2.04f, 0.61f, -3.93f, 1.66f, -5.51f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.39f, 18.38f)
                close()
                moveTo(11f, 18f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-1f)
                lineToRelative(-4.79f, -4.79f)
                curveTo(4.08f, 10.79f, 4f, 11.38f, 4f, 12f)
                curveToRelative(0f, 4.08f, 3.05f, 7.44f, 7f, 7.93f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _PublicOff!!
    }

@Suppress("ObjectPropertyName")
private var _PublicOff: ImageVector? = null
