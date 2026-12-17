package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Timer10Select: ImageVector
    get() {
        if (_Timer10Select != null) {
            return _Timer10Select!!
        }
        _Timer10Select = ImageVector.Builder(
            name = "Timer10Select",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                moveToRelative(0f, -3f)
                horizontalLineToRelative(-3f)
                curveTo(8.34f, 5f, 7f, 6.34f, 7f, 8f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(3f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                close()
                moveTo(2.5f, 8f)
                horizontalLineTo(3f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveTo(6f, 18.33f, 6f, 17.5f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(2.5f)
                curveTo(1.67f, 5f, 1f, 5.67f, 1f, 6.5f)
                reflectiveCurveTo(1.67f, 8f, 2.5f, 8f)
                close()
                moveToRelative(16f, 3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.68f, -1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Timer10Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer10Select: ImageVector? = null
