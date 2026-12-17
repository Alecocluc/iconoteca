package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Primefaces: ImageVector
    get() {
        if (_Primefaces != null) {
            return _Primefaces!!
        }
        _Primefaces = ImageVector.Builder(
            name = "Primefaces",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.43f, 0f)
                lineTo(3.875f, 2.564f)
                lineToRelative(3.833f, 0.367f)
                lineTo(8.988f, 0f)
                close()
                moveToRelative(3.104f, 0f)
                lineTo(8.081f, 3.465f)
                lineTo(1.5f, 2.931f)
                lineToRelative(1.094f, 4.58f)
                lineToRelative(7.853f, 2.931f)
                horizontalLineToRelative(1.095f)
                verticalLineTo(0f)
                close()
                moveToRelative(2.74f, 0f)
                verticalLineToRelative(10.442f)
                horizontalLineToRelative(1.278f)
                lineToRelative(7.853f, -2.93f)
                lineToRelative(1.095f, -4.58f)
                lineToRelative(-6.756f, 0.547f)
                lineTo(14.283f, 0f)
                close()
                moveToRelative(2.556f, 0f)
                lineToRelative(1.28f, 2.931f)
                lineToRelative(3.834f, -0.367f)
                lineTo(17.387f, 0f)
                close()
                moveTo(2.778f, 8.244f)
                verticalLineToRelative(6.229f)
                lineToRelative(4.383f, 3.663f)
                verticalLineToRelative(-5.68f)
                lineToRelative(1.278f, -1.83f)
                lineToRelative(-1.643f, 0.366f)
                lineToRelative(-2.009f, -2.016f)
                close()
                moveToRelative(18.261f, 0f)
                lineToRelative(-2.009f, 0.732f)
                lineToRelative(-2.009f, 2.016f)
                lineToRelative(-1.643f, -0.367f)
                lineToRelative(1.278f, 1.832f)
                verticalLineToRelative(5.68f)
                lineToRelative(4.383f, -3.664f)
                close()
                moveTo(9.17f, 10.625f)
                lineToRelative(-1.462f, 2.199f)
                verticalLineToRelative(8.243f)
                lineToRelative(1.097f, 1.65f)
                lineTo(10.083f, 24f)
                horizontalLineToRelative(3.652f)
                lineToRelative(1.278f, -1.284f)
                lineToRelative(1.096f, -1.649f)
                verticalLineToRelative(-8.243f)
                lineToRelative(-1.46f, -2.199f)
                lineToRelative(-0.914f, 0.55f)
                horizontalLineToRelative(-3.652f)
                close()
                moveToRelative(-4.383f, 6.23f)
                verticalLineToRelative(2.38f)
                lineToRelative(2.374f, 2.382f)
                verticalLineTo(18.87f)
                close()
                moveToRelative(14.243f, 0f)
                lineToRelative(-2.374f, 2.015f)
                verticalLineToRelative(2.747f)
                lineToRelative(2.374f, -2.381f)
                close()
            }
        }.build()
        return _Primefaces!!
    }

@Suppress("ObjectPropertyName")
private var _Primefaces: ImageVector? = null
