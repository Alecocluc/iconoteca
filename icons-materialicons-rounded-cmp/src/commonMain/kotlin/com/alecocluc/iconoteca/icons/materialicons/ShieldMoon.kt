package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ShieldMoon: ImageVector
    get() {
        if (_ShieldMoon != null) {
            return _ShieldMoon!!
        }
        _ShieldMoon = ImageVector.Builder(
            name = "ShieldMoon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.3f, 2.26f)
                lineToRelative(-6f, 2.25f)
                curveTo(4.52f, 4.81f, 4f, 5.55f, 4f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f)
                curveToRelative(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0f)
                curveToRelative(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f)
                verticalLineToRelative(-4.7f)
                arcToRelative(2f, 2f, 0f, false, false, -1.3f, -1.87f)
                lineToRelative(-6f, -2.25f)
                curveToRelative(-0.45f, -0.18f, -0.95f, -0.18f, -1.4f, -0.01f)
                close()
                moveToRelative(4.67f, 12.15f)
                curveToRelative(-1.84f, 2.17f, -5.21f, 2.1f, -6.96f, -0.07f)
                curveToRelative(-2.19f, -2.72f, -0.65f, -6.72f, 2.69f, -7.33f)
                curveToRelative(0.34f, -0.06f, 0.63f, 0.27f, 0.51f, 0.6f)
                curveToRelative(-0.46f, 1.23f, -0.39f, 2.64f, 0.32f, 3.86f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 3.18f, 2.2f)
                curveToRelative(0.34f, 0.05f, 0.49f, 0.47f, 0.26f, 0.74f)
                close()
            }
        }.build()
        return _ShieldMoon!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldMoon: ImageVector? = null
