package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PersonArmsSpread: ImageVector
    get() {
        if (_PersonArmsSpread != null) {
            return _PersonArmsSpread!!
        }
        _PersonArmsSpread = ImageVector.Builder(
            name = "PersonArmsSpread",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.4f, 86.85f)
                arcTo(23.55f, 23.55f, 0f, false, false, 212f, 68f)
                horizontalLineTo(150.59f)
                arcToRelative(36f, 36f, 0f, true, false, -45.18f, 0f)
                horizontalLineTo(44f)
                arcTo(24f, 24f, 0f, false, false, 34f, 113.79f)
                lineToRelative(0.19f, 0.09f)
                lineToRelative(47.63f, 21f)
                lineTo(61.76f, 211f)
                arcToRelative(24f, 24f, 0f, false, false, 12.11f, 30.74f)
                arcTo(23.77f, 23.77f, 0f, false, false, 84f, 244f)
                arcToRelative(24f, 24f, 0f, false, false, 21.52f, -13.29f)
                lineTo(128f, 191.91f)
                lineToRelative(22.51f, 38.8f)
                arcTo(24f, 24f, 0f, false, false, 194.24f, 211f)
                lineToRelative(-20f, -76.15f)
                lineToRelative(47.63f, -21f)
                lineToRelative(0.19f, -0.09f)
                arcTo(23.55f, 23.55f, 0f, false, false, 235.4f, 86.85f)
                close()
                moveTo(128f, 28f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 28f)
                close()
                moveToRelative(27.16f, 89f)
                arcToRelative(12f, 12f, 0f, false, false, -6.77f, 14f)
                lineTo(171.26f, 218f)
                arcToRelative(11.87f, 11.87f, 0f, false, false, 0.73f, 2f)
                curveToRelative(-0.15f, -0.32f, -0.32f, -0.64f, -0.5f, -0.95f)
                lineTo(138.38f, 162f)
                arcToRelative(12f, 12f, 0f, false, false, -20.76f, 0f)
                lineTo(84.51f, 219.05f)
                curveToRelative(-0.18f, 0.31f, -0.35f, 0.63f, -0.5f, 0.95f)
                arcToRelative(11.87f, 11.87f, 0f, false, false, 0.73f, -2f)
                lineToRelative(22.87f, -86.92f)
                arcToRelative(12f, 12f, 0f, false, false, -6.77f, -14f)
                lineTo(44f, 92f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _PersonArmsSpread!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArmsSpread: ImageVector? = null
