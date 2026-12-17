package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Flag: ImageVector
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
                moveTo(32.14f, 38.88f)
                arcTo(12f, 12f, 0f, false, false, 28f, 48f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(173.72f)
                curveToRelative(22.84f, -17.12f, 42.1f, -9.12f, 70.68f, 5f)
                curveToRelative(16.23f, 8f, 34.74f, 17.2f, 54.8f, 17.2f)
                curveToRelative(14.72f, 0f, 30.28f, -4.94f, 46.38f, -18.88f)
                arcTo(12f, 12f, 0f, false, false, 228f, 168f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -19.86f, -9.07f)
                curveToRelative(-24.71f, 21.41f, -44.53f, 13.31f, -74.82f, -1.68f)
                curveTo(105.19f, 23.27f, 70.17f, 5.94f, 32.14f, 38.88f)
                close()
                moveTo(204f, 162.26f)
                curveToRelative(-22.84f, 17.13f, -42.1f, 9.11f, -70.68f, -5f)
                curveTo(110.16f, 145.76f, 82.33f, 132f, 52f, 145.87f)
                verticalLineTo(53.69f)
                curveToRelative(22.84f, -17.12f, 42.1f, -9.12f, 70.68f, 5f)
                curveToRelative(16.23f, 8f, 34.74f, 17.2f, 54.8f, 17.2f)
                arcTo(63f, 63f, 0f, false, false, 204f, 70.08f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
