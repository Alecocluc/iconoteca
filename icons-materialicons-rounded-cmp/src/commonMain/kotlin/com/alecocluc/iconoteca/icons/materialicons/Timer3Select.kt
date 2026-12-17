package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Timer3Select: ImageVector
    get() {
        if (_Timer3Select != null) {
            return _Timer3Select!!
        }
        _Timer3Select = ImageVector.Builder(
            name = "Timer3Select",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.68f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(16f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.82f, 0f, -1.5f, -0.68f, -1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.82f, 0.68f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(20f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveTo(4f, 6.5f)
                curveTo(4f, 7.33f, 4.67f, 8f, 5.5f, 8f)
                horizontalLineTo(10f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveToRelative(0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(10f)
                verticalLineTo(16f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveTo(4.67f, 19f, 5.5f, 19f)
                horizontalLineTo(10f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                verticalLineToRelative(-1.9f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -2.1f, -2.1f)
                arcTo(2.1f, 2.1f, 0f, false, false, 13f, 9.9f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 5f, 4f, 5.67f, 4f, 6.5f)
                close()
            }
        }.build()
        return _Timer3Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3Select: ImageVector? = null
