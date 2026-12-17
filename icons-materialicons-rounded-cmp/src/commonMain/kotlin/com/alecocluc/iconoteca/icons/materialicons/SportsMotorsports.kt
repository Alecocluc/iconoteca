package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsMotorsports: ImageVector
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
            ) {
                moveTo(12f, 11.39f)
                curveToRelative(0f, -0.65f, -0.39f, -1.23f, -0.98f, -1.48f)
                lineTo(5.44f, 7.55f)
                curveToRelative(-1.48f, 1.68f, -2.32f, 3.7f, -2.8f, 5.45f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.89f, 0f, 1.61f, -0.72f, 1.61f, -1.61f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.96f, 11.22f)
                curveToRelative(-0.41f, -4.41f, -4.56f, -7.49f, -8.98f, -7.2f)
                curveToRelative(-2.51f, 0.16f, -4.44f, 0.94f, -5.93f, 2.04f)
                lineToRelative(4.74f, 2.01f)
                curveToRelative(1.33f, 0.57f, 2.2f, 1.87f, 2.2f, 3.32f)
                curveToRelative(0f, 1.99f, -1.62f, 3.61f, -3.61f, 3.61f)
                horizontalLineTo(2.21f)
                curveTo(2f, 16.31f, 2f, 17.2f, 2f, 17.2f)
                verticalLineToRelative(0.8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(4.67f, 0f, 8.41f, -4.01f, 7.96f, -8.78f)
                close()
            }
        }.build()
        return _SportsMotorsports!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMotorsports: ImageVector? = null
