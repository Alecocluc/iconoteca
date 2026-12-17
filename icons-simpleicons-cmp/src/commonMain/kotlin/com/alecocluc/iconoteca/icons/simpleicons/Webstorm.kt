package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Webstorm: ImageVector
    get() {
        if (_Webstorm != null) {
            return _Webstorm!!
        }
        _Webstorm = ImageVector.Builder(
            name = "Webstorm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(17.889f, 2.889f)
                curveToRelative(1.444f, 0f, 2.667f, 0.444f, 3.667f, 1.278f)
                lineToRelative(-1.111f, 1.667f)
                curveToRelative(-0.889f, -0.611f, -1.722f, -1f, -2.556f, -1f)
                reflectiveCurveToRelative(-1.278f, 0.389f, -1.278f, 0.889f)
                verticalLineToRelative(0.056f)
                curveToRelative(0f, 0.667f, 0.444f, 0.889f, 2.111f, 1.333f)
                curveToRelative(2f, 0.556f, 3.111f, 1.278f, 3.111f, 3f)
                verticalLineToRelative(0.056f)
                curveToRelative(0f, 2f, -1.5f, 3.111f, -3.611f, 3.111f)
                curveToRelative(-1.5f, -0.056f, -3f, -0.611f, -4.167f, -1.667f)
                lineToRelative(1.278f, -1.556f)
                curveToRelative(0.889f, 0.722f, 1.833f, 1.222f, 2.944f, 1.222f)
                curveToRelative(0.889f, 0f, 1.389f, -0.333f, 1.389f, -0.944f)
                verticalLineToRelative(-0.056f)
                curveToRelative(0f, -0.556f, -0.333f, -0.833f, -2f, -1.278f)
                curveToRelative(-2f, -0.5f, -3.222f, -1.056f, -3.222f, -3.056f)
                verticalLineToRelative(-0.056f)
                curveToRelative(0f, -1.833f, 1.444f, -3f, 3.444f, -3f)
                close()
                moveToRelative(-16.111f, 0.222f)
                horizontalLineToRelative(2.278f)
                lineToRelative(1.5f, 5.778f)
                lineToRelative(1.722f, -5.778f)
                horizontalLineToRelative(1.667f)
                lineToRelative(1.667f, 5.778f)
                lineToRelative(1.5f, -5.778f)
                horizontalLineToRelative(2.333f)
                lineToRelative(-2.833f, 9.944f)
                horizontalLineTo(9.723f)
                lineTo(8.112f, 7.277f)
                lineToRelative(-1.667f, 5.778f)
                horizontalLineTo(4.612f)
                lineTo(1.779f, 3.111f)
                close()
                moveToRelative(0.5f, 16.389f)
                horizontalLineToRelative(9f)
                verticalLineTo(21f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _Webstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Webstorm: ImageVector? = null
