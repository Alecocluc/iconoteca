package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ScreenRotationAlt: ImageVector
    get() {
        if (_ScreenRotationAlt != null) {
            return _ScreenRotationAlt!!
        }
        _ScreenRotationAlt = ImageVector.Builder(
            name = "ScreenRotationAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.53f, 9.29f)
                curveToRelative(0.63f, 0.63f, 0.18f, 1.71f, -0.71f, 1.71f)
                curveToRelative(-0.27f, 0f, -0.52f, -0.11f, -0.71f, -0.29f)
                lineTo(10.4f, 4f)
                lineTo(5.41f, 9f)
                horizontalLineTo(7f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1.59f)
                lineToRelative(5f, -5f)
                curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0f)
                lineToRelative(6.7f, 6.7f)
                close()
                moveTo(5.47f, 14.71f)
                curveToRelative(-0.63f, -0.63f, -0.18f, -1.71f, 0.71f, -1.71f)
                curveToRelative(0.27f, 0f, 0.52f, 0.11f, 0.71f, 0.29f)
                lineTo(13.6f, 20f)
                lineToRelative(4.99f, -5f)
                horizontalLineTo(17f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-1.59f)
                lineToRelative(-5f, 5f)
                curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0f)
                lineToRelative(-6.7f, -6.7f)
                close()
            }
        }.build()
        return _ScreenRotationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenRotationAlt: ImageVector? = null
