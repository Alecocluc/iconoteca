package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SportsMotorsports: ImageVector
    get() {
        if (_SportsMotorsports != null) {
            return _SportsMotorsports!!
        }
        _SportsMotorsports = ImageVector.Builder(
            name = "SportsMotorsports",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13.56f, 6f)
                curveToRelative(-0.15f, 0f, -0.29f, 0f, -0.44f, 0.01f)
                curveToRelative(-1.45f, 0.1f, -2.72f, 0.43f, -3.82f, 0.99f)
                lineToRelative(2.5f, 1.06f)
                curveToRelative(1.33f, 0.57f, 2.2f, 1.87f, 2.2f, 3.32f)
                curveToRelative(0f, 1.99f, -1.62f, 3.61f, -3.61f, 3.61f)
                horizontalLineTo(4.24f)
                curveTo(4.01f, 16.28f, 4f, 17.19f, 4f, 17.2f)
                verticalLineToRelative(0.8f)
                horizontalLineToRelative(10f)
                curveToRelative(1.68f, 0f, 3.3f, -0.71f, 4.44f, -1.96f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 1.54f, -4.63f)
                curveTo(19.69f, 8.37f, 16.87f, 6f, 13.56f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.96f, 11.22f)
                curveTo(21.57f, 7.01f, 17.76f, 4f, 13.56f, 4f)
                curveToRelative(-0.19f, 0f, -0.38f, 0.01f, -0.57f, 0.02f)
                curveTo(2f, 4.74f, 2f, 17.2f, 2f, 17.2f)
                verticalLineToRelative(0.8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(4.67f, 0f, 8.41f, -4.01f, 7.96f, -8.78f)
                close()
                moveToRelative(-16.7f, 0.34f)
                curveToRelative(0.57f, -1.29f, 1.28f, -2.35f, 2.14f, -3.19f)
                lineToRelative(3.62f, 1.53f)
                curveToRelative(0.6f, 0.25f, 0.98f, 0.83f, 0.98f, 1.48f)
                curveToRelative(0f, 0.89f, -0.72f, 1.61f, -1.61f, 1.61f)
                horizontalLineTo(4.72f)
                curveToRelative(0.15f, -0.46f, 0.32f, -0.94f, 0.54f, -1.43f)
                close()
                moveToRelative(13.18f, 4.48f)
                arcTo(6.022f, 6.022f, 0f, false, true, 14f, 18f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.8f)
                curveToRelative(0f, -0.02f, 0.01f, -0.92f, 0.24f, -2.2f)
                horizontalLineToRelative(6.15f)
                curveToRelative(1.99f, 0f, 3.61f, -1.62f, 3.61f, -3.61f)
                curveToRelative(0f, -1.45f, -0.87f, -2.76f, -2.2f, -3.32f)
                lineTo(9.3f, 7.01f)
                curveToRelative(1.1f, -0.57f, 2.37f, -0.9f, 3.82f, -0.99f)
                curveToRelative(0.15f, -0.02f, 0.3f, -0.02f, 0.44f, -0.02f)
                curveToRelative(3.31f, 0f, 6.13f, 2.37f, 6.41f, 5.41f)
                curveToRelative(0.16f, 1.72f, -0.38f, 3.36f, -1.53f, 4.63f)
                close()
            }
        }.build()
        return _SportsMotorsports!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMotorsports: ImageVector? = null
