package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HourglassTop: ImageVector
    get() {
        if (_HourglassTop != null) {
            return _HourglassTop!!
        }
        _HourglassTop = ImageVector.Builder(
            name = "HourglassTop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                lineToRelative(0.01f, 3.18f)
                curveToRelative(0f, 0.53f, 0.21f, 1.03f, 0.58f, 1.41f)
                lineTo(10f, 12f)
                lineToRelative(-3.41f, 3.43f)
                curveToRelative(-0.37f, 0.37f, -0.58f, 0.88f, -0.58f, 1.41f)
                lineTo(6f, 20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3.16f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.58f, -1.41f)
                lineTo(14f, 12f)
                lineToRelative(3.41f, -3.4f)
                curveToRelative(0.38f, -0.38f, 0.59f, -0.89f, 0.59f, -1.42f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(8f, 14.91f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2.09f)
                curveToRelative(0f, -0.27f, 0.11f, -0.52f, 0.29f, -0.71f)
                lineTo(12f, 12.5f)
                lineToRelative(3.71f, 3.71f)
                curveToRelative(0.18f, 0.18f, 0.29f, 0.44f, 0.29f, 0.7f)
                close()
            }
        }.build()
        return _HourglassTop!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassTop: ImageVector? = null
