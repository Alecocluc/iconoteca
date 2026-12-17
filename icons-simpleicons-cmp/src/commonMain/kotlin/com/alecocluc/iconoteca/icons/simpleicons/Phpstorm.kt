package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Phpstorm: ImageVector
    get() {
        if (_Phpstorm != null) {
            return _Phpstorm!!
        }
        _Phpstorm = ImageVector.Builder(
            name = "Phpstorm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.833f, 6.611f)
                verticalLineToRelative(-0.055f)
                curveToRelative(0f, -1f, -0.667f, -1.5f, -1.778f, -1.5f)
                horizontalLineTo(4.389f)
                verticalLineToRelative(3.056f)
                horizontalLineToRelative(1.722f)
                curveToRelative(1.111f, -0.001f, 1.722f, -0.668f, 1.722f, -1.501f)
                close()
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(2.167f, 3.111f)
                horizontalLineToRelative(4.056f)
                curveToRelative(2.389f, 0f, 3.833f, 1.389f, 3.833f, 3.445f)
                verticalLineToRelative(0.055f)
                curveToRelative(0f, 2.333f, -1.778f, 3.5f, -4.056f, 3.5f)
                horizontalLineTo(4.333f)
                verticalLineToRelative(3f)
                horizontalLineTo(2.167f)
                verticalLineToRelative(-10f)
                close()
                moveTo(11.278f, 21f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(21f)
                close()
                moveTo(18.5f, 10.222f)
                curveToRelative(0f, 2f, -1.5f, 3.111f, -3.667f, 3.111f)
                curveToRelative(-1.5f, -0.056f, -3f, -0.611f, -4.222f, -1.667f)
                lineToRelative(1.278f, -1.556f)
                curveToRelative(0.89f, 0.722f, 1.833f, 1.222f, 3f, 1.222f)
                curveToRelative(0.889f, 0f, 1.444f, -0.333f, 1.444f, -0.944f)
                verticalLineToRelative(-0.056f)
                curveToRelative(0f, -0.555f, -0.333f, -0.833f, -2f, -1.277f)
                curveTo(12.333f, 8.555f, 11f, 8f, 11f, 6f)
                verticalLineToRelative(-0.056f)
                curveToRelative(0f, -1.833f, 1.444f, -3f, 3.5f, -3f)
                curveToRelative(1.444f, 0f, 2.723f, 0.444f, 3.723f, 1.278f)
                lineToRelative(-1.167f, 1.667f)
                curveToRelative(-0.889f, -0.611f, -1.777f, -1f, -2.611f, -1f)
                curveToRelative(-0.833f, 0f, -1.278f, 0.389f, -1.278f, 0.889f)
                verticalLineToRelative(0.056f)
                curveToRelative(0f, 0.667f, 0.445f, 0.889f, 2.167f, 1.333f)
                curveToRelative(2f, 0.556f, 3.167f, 1.278f, 3.167f, 3f)
                verticalLineToRelative(0.055f)
                close()
            }
        }.build()
        return _Phpstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Phpstorm: ImageVector? = null
