package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.39f, 45.06f)
                arcToRelative(4f, 4f, 0f, false, false, -1.39f, 3f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(169.87f)
                curveToRelative(29.41f, -24.39f, 55.08f, -11.69f, 82.23f, 1.73f)
                curveToRelative(16.5f, 8.17f, 33.33f, 16.5f, 51.13f, 16.5f)
                curveToRelative(13.14f, 0f, 26.81f, -4.55f, 41.26f, -17.06f)
                arcToRelative(4f, 4f, 0f, false, false, 1.38f, -3f)
                verticalLineToRelative(-120f)
                arcToRelative(4f, 4f, 0f, false, false, -6.62f, -3f)
                curveToRelative(-30f, 26f, -56f, 13.07f, -83.61f, -0.57f)
                curveTo(101.07f, 30.28f, 71.4f, 15.62f, 37.39f, 45.06f)
                close()
                moveTo(212f, 166.17f)
                curveToRelative(-29.41f, 24.4f, -55.08f, 11.7f, -82.23f, -1.73f)
                curveToRelative(-26.82f, -13.27f, -54.5f, -27f, -85.77f, -4.66f)
                verticalLineTo(49.92f)
                curveToRelative(29.41f, -24.4f, 55.08f, -11.7f, 82.23f, 1.73f)
                curveToRelative(26.82f, 13.27f, 54.5f, 27f, 85.77f, 4.66f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
