package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PublicOff: ImageVector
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
                moveToRelative(9.49f, 13.73f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-1.56f, -1.56f)
                curveToRelative(-2.07f, 1.37f, -4.68f, 2f, -7.45f, 1.48f)
                curveToRelative(-3.95f, -0.75f, -7.13f, -3.92f, -7.88f, -7.88f)
                curveToRelative(-0.52f, -2.77f, 0.1f, -5.38f, 1.48f, -7.45f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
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
