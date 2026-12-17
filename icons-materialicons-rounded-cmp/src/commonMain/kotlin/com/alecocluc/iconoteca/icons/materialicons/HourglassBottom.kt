package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HourglassBottom: ImageVector
    get() {
        if (_HourglassBottom != null) {
            return _HourglassBottom!!
        }
        _HourglassBottom = ImageVector.Builder(
            name = "HourglassBottom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 22f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                lineToRelative(-0.01f, -3.18f)
                curveToRelative(0f, -0.53f, -0.21f, -1.03f, -0.58f, -1.41f)
                lineTo(14f, 12f)
                lineToRelative(3.41f, -3.43f)
                curveToRelative(0.37f, -0.37f, 0.58f, -0.88f, 0.58f, -1.41f)
                lineTo(18f, 4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3.16f)
                curveToRelative(0f, 0.53f, 0.21f, 1.04f, 0.58f, 1.42f)
                lineTo(10f, 12f)
                lineToRelative(-3.41f, 3.4f)
                curveToRelative(-0.38f, 0.38f, -0.59f, 0.89f, -0.59f, 1.42f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                close()
                moveTo(8f, 7.09f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2.09f)
                curveToRelative(0f, 0.27f, -0.11f, 0.52f, -0.29f, 0.71f)
                lineTo(12f, 11.5f)
                lineTo(8.29f, 7.79f)
                curveToRelative(-0.18f, -0.18f, -0.29f, -0.44f, -0.29f, -0.7f)
                close()
            }
        }.build()
        return _HourglassBottom!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassBottom: ImageVector? = null
