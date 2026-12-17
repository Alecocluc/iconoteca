package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RvHookup: ImageVector
    get() {
        if (_RvHookup != null) {
            return _RvHookup!!
        }
        _RvHookup = ImageVector.Builder(
            name = "RvHookup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 17f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.74f)
                curveToRelative(0f, -0.46f, -0.56f, -0.7f, -0.89f, -0.37f)
                lineTo(4.37f, 9.63f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.53f, 0f, 0.74f)
                lineToRelative(1.74f, 1.74f)
                curveToRelative(0.33f, 0.33f, 0.89f, 0.1f, 0.89f, -0.37f)
                verticalLineTo(11f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-10f, 3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(7f, -6f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-8f, -8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(0.74f)
                curveToRelative(0f, 0.46f, 0.56f, 0.7f, 0.89f, 0.37f)
                lineToRelative(1.74f, -1.74f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.53f, 0f, -0.74f)
                lineToRelative(-1.74f, -1.74f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, -0.89f, 0.37f)
                verticalLineTo(4f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _RvHookup!!
    }

@Suppress("ObjectPropertyName")
private var _RvHookup: ImageVector? = null
