package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Thunderstorm: ImageVector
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
                moveToRelative(-1.97f, 13.09f)
                lineToRelative(-0.84f, -0.42f)
                lineToRelative(0.9f, -1.03f)
                curveToRelative(0.36f, -0.42f, 0.32f, -1.05f, -0.09f, -1.41f)
                curveToRelative(-0.42f, -0.36f, -1.05f, -0.32f, -1.41f, 0.09f)
                lineToRelative(-1.75f, 2f)
                curveToRelative(-0.2f, 0.23f, -0.29f, 0.55f, -0.23f, 0.85f)
                curveToRelative(0.06f, 0.3f, 0.26f, 0.56f, 0.53f, 0.7f)
                lineToRelative(0.84f, 0.42f)
                lineToRelative(-0.9f, 1.03f)
                curveToRelative(-0.36f, 0.42f, -0.32f, 1.05f, 0.09f, 1.41f)
                curveToRelative(0.19f, 0.17f, 0.42f, 0.25f, 0.66f, 0.25f)
                curveToRelative(0.28f, 0f, 0.55f, -0.12f, 0.75f, -0.34f)
                lineToRelative(1.75f, -2f)
                curveToRelative(0.2f, -0.23f, 0.29f, -0.55f, 0.23f, -0.85f)
                arcToRelative(0.982f, 0.982f, 0f, false, false, -0.53f, -0.7f)
                close()
                moveToRelative(-6f, 0f)
                lineToRelative(-0.85f, -0.43f)
                lineToRelative(0.9f, -1.03f)
                curveToRelative(0.36f, -0.42f, 0.32f, -1.05f, -0.09f, -1.41f)
                curveToRelative(-0.42f, -0.36f, -1.05f, -0.32f, -1.41f, 0.09f)
                lineToRelative(-1.75f, 2f)
                curveToRelative(-0.2f, 0.23f, -0.29f, 0.55f, -0.23f, 0.85f)
                curveToRelative(0.06f, 0.3f, 0.26f, 0.56f, 0.53f, 0.7f)
                lineToRelative(0.84f, 0.42f)
                lineTo(7f, 22.34f)
                curveToRelative(-0.36f, 0.42f, -0.32f, 1.05f, 0.09f, 1.41f)
                curveToRelative(0.19f, 0.17f, 0.43f, 0.25f, 0.66f, 0.25f)
                curveToRelative(0.28f, 0f, 0.55f, -0.12f, 0.75f, -0.34f)
                lineToRelative(1.75f, -2f)
                curveToRelative(0.2f, -0.23f, 0.29f, -0.55f, 0.23f, -0.85f)
                arcToRelative(0.982f, 0.982f, 0f, false, false, -0.53f, -0.7f)
                close()
            }
        }.build()
        return _Thunderstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Thunderstorm: ImageVector? = null
