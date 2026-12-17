package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PanoramaVertical: ImageVector
    get() {
        if (_PanoramaVertical != null) {
            return _PanoramaVertical!!
        }
        _PanoramaVertical = ImageVector.Builder(
            name = "PanoramaVertical",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.54f, 4f)
                curveToRelative(0.77f, 2.6f, 1.16f, 5.28f, 1.16f, 8f)
                curveToRelative(0f, 2.72f, -0.39f, 5.4f, -1.16f, 8f)
                horizontalLineToRelative(10.91f)
                curveToRelative(-0.77f, -2.6f, -1.16f, -5.28f, -1.16f, -8f)
                curveToRelative(0f, -2.72f, 0.39f, -5.4f, 1.16f, -8f)
                horizontalLineTo(6.54f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.94f, 21.12f)
                curveToRelative(-1.1f, -2.94f, -1.64f, -6.03f, -1.64f, -9.12f)
                curveToRelative(0f, -3.09f, 0.55f, -6.18f, 1.64f, -9.12f)
                arcToRelative(0.94f, 0.94f, 0f, false, false, 0.06f, -0.31f)
                curveToRelative(0f, -0.34f, -0.23f, -0.57f, -0.63f, -0.57f)
                horizontalLineTo(4.63f)
                curveToRelative(-0.4f, 0f, -0.63f, 0.23f, -0.63f, 0.57f)
                curveToRelative(0f, 0.1f, 0.02f, 0.2f, 0.06f, 0.31f)
                curveTo(5.16f, 5.82f, 5.71f, 8.91f, 5.71f, 12f)
                curveToRelative(0f, 3.09f, -0.55f, 6.18f, -1.64f, 9.12f)
                curveToRelative(-0.05f, 0.11f, -0.07f, 0.22f, -0.07f, 0.31f)
                curveToRelative(0f, 0.33f, 0.23f, 0.57f, 0.63f, 0.57f)
                horizontalLineToRelative(14.75f)
                curveToRelative(0.39f, 0f, 0.63f, -0.24f, 0.63f, -0.57f)
                curveToRelative(-0.01f, -0.1f, -0.03f, -0.2f, -0.07f, -0.31f)
                close()
                moveTo(17.45f, 20f)
                horizontalLineTo(6.54f)
                curveToRelative(0.77f, -2.6f, 1.16f, -5.28f, 1.16f, -8f)
                curveToRelative(0f, -2.72f, -0.39f, -5.4f, -1.16f, -8f)
                horizontalLineToRelative(10.91f)
                curveToRelative(-0.77f, 2.6f, -1.16f, 5.28f, -1.16f, 8f)
                curveToRelative(0f, 2.72f, 0.39f, 5.4f, 1.16f, 8f)
                close()
            }
        }.build()
        return _PanoramaVertical!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaVertical: ImageVector? = null
