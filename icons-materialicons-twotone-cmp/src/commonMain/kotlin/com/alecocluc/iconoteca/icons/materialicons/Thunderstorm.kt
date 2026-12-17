package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Thunderstorm: ImageVector
    get() {
        if (_Thunderstorm != null) {
            return _Thunderstorm!!
        }
        _Thunderstorm = ImageVector.Builder(
            name = "Thunderstorm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(17.73f, 9.01f)
                lineToRelative(-1.53f, -0.14f)
                lineToRelative(-0.25f, -1.52f)
                curveTo(15.63f, 5.44f, 13.94f, 4f, 12f, 4f)
                curveToRelative(-1.44f, 0f, -2.77f, 0.78f, -3.48f, 2.04f)
                lineToRelative(-0.49f, 0.87f)
                lineToRelative(-0.99f, 0.13f)
                arcTo(3.51f, 3.51f, 0f, false, false, 4f, 10.5f)
                curveTo(4f, 12.43f, 5.57f, 14f, 7.5f, 14f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                curveToRelative(0f, -1.28f, -0.99f, -2.37f, -2.27f, -2.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.92f, 7.02f)
                curveTo(17.45f, 4.18f, 14.97f, 2f, 12f, 2f)
                curveTo(9.82f, 2f, 7.83f, 3.18f, 6.78f, 5.06f)
                curveTo(4.09f, 5.41f, 2f, 7.74f, 2f, 10.5f)
                curveTo(2f, 13.53f, 4.47f, 16f, 7.5f, 16f)
                horizontalLineToRelative(10f)
                curveToRelative(2.48f, 0f, 4.5f, -2.02f, 4.5f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.08f, -4.48f)
                close()
                moveTo(17.5f, 14f)
                horizontalLineToRelative(-10f)
                curveTo(5.57f, 14f, 4f, 12.43f, 4f, 10.5f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, 3.04f, -3.46f)
                lineToRelative(0.99f, -0.13f)
                lineToRelative(0.49f, -0.87f)
                arcTo(3.998f, 3.998f, 0f, false, true, 12f, 4f)
                curveToRelative(1.94f, 0f, 3.63f, 1.44f, 3.95f, 3.35f)
                lineToRelative(0.25f, 1.52f)
                lineToRelative(1.54f, 0.14f)
                curveToRelative(1.27f, 0.12f, 2.26f, 1.21f, 2.26f, 2.49f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveToRelative(-2.7f, 3f)
                lineToRelative(-2.9f, 3.32f)
                lineToRelative(2f, 1f)
                lineTo(11.55f, 24f)
                horizontalLineToRelative(2.65f)
                lineToRelative(2.9f, -3.32f)
                lineToRelative(-2f, -1f)
                lineTo(17.45f, 17f)
                close()
                moveToRelative(-6f, 0f)
                lineToRelative(-2.9f, 3.32f)
                lineToRelative(2f, 1f)
                lineTo(5.55f, 24f)
                horizontalLineTo(8.2f)
                lineToRelative(2.9f, -3.32f)
                lineToRelative(-2f, -1f)
                lineTo(11.45f, 17f)
                close()
            }
        }.build()
        return _Thunderstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Thunderstorm: ImageVector? = null
