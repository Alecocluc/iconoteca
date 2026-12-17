package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Modal: ImageVector
    get() {
        if (_Modal != null) {
            return _Modal!!
        }
        _Modal = ImageVector.Builder(
            name = "Modal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.89f, 5.57f)
                lineTo(0f, 14.002f)
                lineToRelative(2.521f, 4.4f)
                horizontalLineToRelative(5.05f)
                lineToRelative(4.396f, -7.718f)
                lineToRelative(4.512f, 7.709f)
                lineToRelative(4.996f, 0.037f)
                lineTo(24f, 14.057f)
                lineToRelative(-4.857f, -8.452f)
                lineToRelative(-5.073f, -0.015f)
                lineToRelative(-2.076f, 3.598f)
                lineTo(9.94f, 5.57f)
                close()
                moveToRelative(0.837f, 0.729f)
                horizontalLineToRelative(3.787f)
                lineToRelative(1.845f, 3.252f)
                horizontalLineTo(7.572f)
                close()
                moveToRelative(9.189f, 0.021f)
                lineToRelative(3.803f, 0.012f)
                lineToRelative(4.228f, 7.355f)
                lineToRelative(-3.736f, -0.027f)
                close()
                moveToRelative(-9.82f, 0.346f)
                lineTo(6.94f, 9.914f)
                lineToRelative(-4.209f, 7.389f)
                lineToRelative(-1.892f, -3.3f)
                close()
                moveToRelative(9.187f, 0.014f)
                lineToRelative(4.297f, 7.343f)
                lineToRelative(-1.892f, 3.282f)
                lineToRelative(-4.3f, -7.344f)
                close()
                moveToRelative(-6.713f, 3.6f)
                horizontalLineToRelative(3.79f)
                lineToRelative(-4.212f, 7.394f)
                horizontalLineTo(3.361f)
                close()
                moveToRelative(11.64f, 4.109f)
                lineToRelative(3.74f, 0.027f)
                lineToRelative(-1.893f, 3.281f)
                lineToRelative(-3.74f, -0.027f)
                close()
            }
        }.build()
        return _Modal!!
    }

@Suppress("ObjectPropertyName")
private var _Modal: ImageVector? = null
