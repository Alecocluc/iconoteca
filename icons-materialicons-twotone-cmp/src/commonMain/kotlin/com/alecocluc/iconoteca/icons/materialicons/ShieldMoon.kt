package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ShieldMoon: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 4f, 2.55f, 7.7f, 6f, 8.83f)
                curveToRelative(3.45f, -1.13f, 6f, -4.82f, 6f, -8.83f)
                verticalLineToRelative(-4.7f)
                lineToRelative(-6f, -2.25f)
                lineToRelative(-6f, 2.25f)
                close()
                moveToRelative(6.21f, 1.22f)
                curveToRelative(-0.46f, 1.23f, -0.39f, 2.64f, 0.32f, 3.86f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 3.18f, 2.2f)
                curveToRelative(0.34f, 0.06f, 0.49f, 0.47f, 0.26f, 0.74f)
                curveToRelative(-1.84f, 2.17f, -5.21f, 2.1f, -6.96f, -0.07f)
                curveToRelative(-2.19f, -2.72f, -0.65f, -6.72f, 2.69f, -7.33f)
                curveToRelative(0.34f, -0.06f, 0.63f, 0.27f, 0.51f, 0.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                lineTo(4f, 5f)
                verticalLineToRelative(6.09f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(4.59f, -1.15f, 8f, -5.86f, 8f, -10.91f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                close()
                moveToRelative(6f, 9.09f)
                curveToRelative(0f, 4f, -2.55f, 7.7f, -6f, 8.83f)
                curveToRelative(-3.45f, -1.13f, -6f, -4.82f, -6f, -8.83f)
                verticalLineToRelative(-4.7f)
                lineToRelative(6f, -2.25f)
                lineToRelative(6f, 2.25f)
                verticalLineToRelative(4.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.01f, 14.33f)
                curveToRelative(1.75f, 2.17f, 5.12f, 2.24f, 6.96f, 0.07f)
                curveToRelative(0.23f, -0.27f, 0.08f, -0.68f, -0.26f, -0.74f)
                arcToRelative(4.491f, 4.491f, 0f, false, true, -3.18f, -2.2f)
                arcToRelative(4.503f, 4.503f, 0f, false, true, -0.32f, -3.86f)
                arcToRelative(0.453f, 0.453f, 0f, false, false, -0.51f, -0.6f)
                curveToRelative(-3.34f, 0.62f, -4.89f, 4.61f, -2.69f, 7.33f)
                close()
            }
        }.build()
        return _ShieldMoon!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldMoon: ImageVector? = null
