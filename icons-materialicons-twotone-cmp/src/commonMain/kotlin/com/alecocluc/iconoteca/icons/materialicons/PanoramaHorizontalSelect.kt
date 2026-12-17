package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PanoramaHorizontalSelect: ImageVector
    get() {
        if (_PanoramaHorizontalSelect != null) {
            return _PanoramaHorizontalSelect!!
        }
        _PanoramaHorizontalSelect = ImageVector.Builder(
            name = "PanoramaHorizontalSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 6.38f)
                verticalLineToRelative(11.25f)
                curveToRelative(2.01f, -0.59f, 4.61f, -1.13f, 8f, -1.13f)
                curveToRelative(3.38f, 0f, 5.99f, 0.54f, 8f, 1.13f)
                verticalLineTo(6.37f)
                curveToRelative(-2.01f, 0.59f, -4.62f, 1.13f, -8f, 1.13f)
                curveToRelative(-2.68f, 0f, -5.42f, -0.39f, -8f, -1.12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.01f, 4f)
                curveTo(20.45f, 4f, 17.4f, 5.5f, 12f, 5.5f)
                curveToRelative(-5.31f, 0f, -8.49f, -1.49f, -9.01f, -1.49f)
                curveToRelative(-0.53f, 0f, -0.99f, 0.44f, -0.99f, 1.01f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.57f, 0.46f, 1f, 0.99f, 1f)
                curveToRelative(0.57f, 0f, 3.55f, -1.5f, 9.01f, -1.5f)
                curveToRelative(5.42f, 0f, 8.44f, 1.5f, 9.01f, 1.5f)
                curveToRelative(0.53f, 0f, 0.99f, -0.43f, 0.99f, -1f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.57f, -0.46f, -1f, -0.99f, -1f)
                close()
                moveTo(20f, 17.63f)
                curveToRelative(-2.01f, -0.59f, -4.62f, -1.13f, -8f, -1.13f)
                curveToRelative(-3.39f, 0f, -5.99f, 0.54f, -8f, 1.13f)
                verticalLineTo(6.38f)
                curveToRelative(2.58f, 0.73f, 5.32f, 1.12f, 8f, 1.12f)
                curveToRelative(3.38f, 0f, 5.99f, -0.54f, 8f, -1.13f)
                verticalLineToRelative(11.26f)
                close()
            }
        }.build()
        return _PanoramaHorizontalSelect!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaHorizontalSelect: ImageVector? = null
