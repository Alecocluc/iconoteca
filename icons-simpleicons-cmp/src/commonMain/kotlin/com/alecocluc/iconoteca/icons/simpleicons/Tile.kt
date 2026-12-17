package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tile: ImageVector
    get() {
        if (_Tile != null) {
            return _Tile!!
        }
        _Tile = ImageVector.Builder(
            name = "Tile",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.486f, 8.483f)
                horizontalLineToRelative(1.617f)
                arcToRelative(0.16f, 0.16f, 0f, false, true, 0.15f, 0.15f)
                verticalLineToRelative(9.706f)
                arcToRelative(0.16f, 0.16f, 0f, false, true, -0.15f, 0.15f)
                horizontalLineTo(7.486f)
                arcToRelative(0.162f, 0.162f, 0f, false, true, -0.15f, -0.15f)
                verticalLineTo(8.633f)
                curveToRelative(0f, -0.075f, 0.075f, -0.15f, 0.15f, -0.15f)
                close()
                moveToRelative(3.536f, -2.972f)
                horizontalLineToRelative(1.617f)
                curveToRelative(0.076f, 0f, 0.151f, 0.075f, 0.151f, 0.15f)
                verticalLineToRelative(12.64f)
                curveToRelative(0f, 0.075f, -0.075f, 0.15f, -0.15f, 0.15f)
                horizontalLineToRelative(-1.618f)
                arcToRelative(0.162f, 0.162f, 0f, false, true, -0.15f, -0.15f)
                verticalLineTo(5.66f)
                curveToRelative(0f, -0.075f, 0.075f, -0.15f, 0.15f, -0.15f)
                close()
                moveTo(5.68f, 8.483f)
                horizontalLineTo(1.918f)
                verticalLineTo(5.66f)
                arcToRelative(0.162f, 0.162f, 0f, false, false, -0.15f, -0.15f)
                horizontalLineTo(0.15f)
                arcToRelative(0.162f, 0.162f, 0f, false, false, -0.15f, 0.15f)
                verticalLineToRelative(7.787f)
                curveToRelative(0f, 2.746f, 2.257f, 5.003f, 5.003f, 5.003f)
                horizontalLineToRelative(0.677f)
                curveToRelative(0.075f, 0f, 0.15f, -0.075f, 0.15f, -0.15f)
                verticalLineToRelative(-1.618f)
                arcToRelative(0.162f, 0.162f, 0f, false, false, -0.15f, -0.15f)
                horizontalLineToRelative(-0.677f)
                arcToRelative(3.099f, 3.099f, 0f, false, true, -3.085f, -3.085f)
                verticalLineToRelative(-3.084f)
                horizontalLineTo(5.68f)
                curveToRelative(0.075f, 0f, 0.15f, -0.076f, 0.15f, -0.15f)
                verticalLineTo(8.595f)
                curveToRelative(0f, -0.076f, -0.075f, -0.113f, -0.15f, -0.113f)
                close()
                moveTo(22.533f, 9.95f)
                arcToRelative(5.018f, 5.018f, 0f, false, false, -7.035f, 0f)
                curveToRelative(-1.956f, 1.918f, -1.918f, 5.078f, 0f, 7.034f)
                curveToRelative(1.919f, 1.956f, 5.079f, 1.919f, 7.035f, 0f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, 0.865f, -1.166f)
                arcToRelative(0.08f, 0.08f, 0f, false, false, -0.075f, -0.075f)
                horizontalLineToRelative(-2.07f)
                lineToRelative(-0.225f, 0.075f)
                curveToRelative(-1.279f, 1.129f, -3.235f, 0.978f, -4.363f, -0.338f)
                curveToRelative(-0.339f, -0.414f, -0.602f, -0.903f, -0.678f, -1.43f)
                curveToRelative(0f, -0.075f, 0.038f, -0.113f, 0.113f, -0.113f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.075f, 0f, 0.15f, -0.075f, 0.15f, -0.15f)
                verticalLineToRelative(-0.301f)
                arcToRelative(5.013f, 5.013f, 0f, false, false, -1.467f, -3.536f)
                close()
                moveToRelative(-0.903f, 2.257f)
                horizontalLineToRelative(-5.266f)
                curveToRelative(-0.076f, 0f, -0.113f, -0.038f, -0.113f, -0.113f)
                arcToRelative(3.066f, 3.066f, 0f, false, true, 2.708f, -1.655f)
                curveToRelative(1.129f, 0f, 2.182f, 0.64f, 2.709f, 1.655f)
                curveToRelative(0f, 0.038f, 0f, 0.075f, -0.038f, 0.113f)
                close()
                moveTo(9.404f, 6.602f)
                arcToRelative(1.09f, 1.09f, 0f, false, true, -1.09f, 1.09f)
                arcToRelative(1.09f, 1.09f, 0f, false, true, -1.091f, -1.09f)
                arcToRelative(1.09f, 1.09f, 0f, false, true, 1.09f, -1.091f)
                arcToRelative(1.09f, 1.09f, 0f, false, true, 1.091f, 1.09f)
                close()
            }
        }.build()
        return _Tile!!
    }

@Suppress("ObjectPropertyName")
private var _Tile: ImageVector? = null
