package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PanoramaHorizontal: ImageVector
    get() {
        if (_PanoramaHorizontal != null) {
            return _PanoramaHorizontal!!
        }
        _PanoramaHorizontal = ImageVector.Builder(
            name = "PanoramaHorizontal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6.55f)
                curveToRelative(2.6f, 0.77f, 5.28f, 1.16f, 8f, 1.16f)
                curveToRelative(2.72f, 0f, 5.41f, -0.39f, 8f, -1.16f)
                verticalLineToRelative(10.91f)
                curveToRelative(-2.6f, -0.77f, -5.28f, -1.16f, -8f, -1.16f)
                curveToRelative(-2.72f, 0f, -5.41f, 0.39f, -8f, 1.16f)
                verticalLineTo(6.55f)
                moveTo(2f, 3.77f)
                verticalLineToRelative(16.47f)
                reflectiveCurveToRelative(0.77f, -0.26f, 0.88f, -0.3f)
                arcTo(26.24f, 26.24f, 0f, false, true, 12f, 18.3f)
                curveToRelative(3.09f, 0f, 6.18f, 0.55f, 9.12f, 1.64f)
                curveToRelative(0.11f, 0.04f, 0.88f, 0.3f, 0.88f, 0.3f)
                verticalLineTo(3.77f)
                reflectiveCurveToRelative(-0.77f, 0.26f, -0.88f, 0.3f)
                curveTo(18.18f, 5.15f, 15.09f, 5.71f, 12f, 5.71f)
                reflectiveCurveToRelative(-6.18f, -0.56f, -9.12f, -1.64f)
                curveToRelative(-0.11f, -0.05f, -0.88f, -0.3f, -0.88f, -0.3f)
                close()
            }
        }.build()
        return _PanoramaHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaHorizontal: ImageVector? = null
