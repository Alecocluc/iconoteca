package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Known: ImageVector
    get() {
        if (_Known != null) {
            return _Known!!
        }
        _Known = ImageVector.Builder(
            name = "Known",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.387f, 16.926f)
                horizontalLineToRelative(0.604f)
                verticalLineToRelative(1.936f)
                horizontalLineToRelative(-6.086f)
                verticalLineToRelative(-1.936f)
                horizontalLineToRelative(0.904f)
                reflectiveCurveToRelative(0.333f, -0.072f, 0.26f, -0.386f)
                lineToRelative(-2.392f, -3.776f)
                lineToRelative(-1.893f, 1.847f)
                verticalLineToRelative(1.322f)
                curveToRelative(0f, 0.653f, 0.324f, 0.993f, 0.687f, 0.993f)
                horizontalLineToRelative(0.844f)
                verticalLineToRelative(1.936f)
                horizontalLineTo(5.414f)
                verticalLineToRelative(-1.936f)
                horizontalLineToRelative(0.741f)
                curveToRelative(0.364f, 0f, 0.688f, -0.34f, 0.688f, -0.993f)
                verticalLineTo(7.992f)
                curveToRelative(0f, -0.364f, -0.324f, -0.855f, -0.688f, -0.855f)
                horizontalLineToRelative(-0.741f)
                verticalLineTo(5.201f)
                horizontalLineToRelative(5.901f)
                verticalLineToRelative(1.936f)
                horizontalLineToRelative(-0.844f)
                curveToRelative(-0.363f, 0f, -0.687f, 0.491f, -0.687f, 0.855f)
                verticalLineToRelative(3.83f)
                lineToRelative(4.087f, -4.144f)
                arcToRelative(0.316f, 0.316f, 0f, false, false, -0.219f, -0.541f)
                horizontalLineToRelative(-0.747f)
                verticalLineTo(5.201f)
                horizontalLineTo(19f)
                verticalLineToRelative(1.936f)
                horizontalLineToRelative(-0.872f)
                curveToRelative(-0.363f, 0f, -0.867f, 0.176f, -1.225f, 0.525f)
                lineToRelative(-3.058f, 2.985f)
                lineToRelative(3.396f, 5.276f)
                curveToRelative(0.304f, 0.434f, 0.772f, 1.003f, 1.146f, 1.003f)
                close()
                moveTo(24f, 12f)
                curveToRelative(0f, 6.627f, -5.373f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.373f, 12f, 12f)
                close()
                moveToRelative(-1.684f, 0f)
                curveToRelative(0f, -5.697f, -4.619f, -10.316f, -10.316f, -10.316f)
                curveTo(6.303f, 1.684f, 1.684f, 6.303f, 1.684f, 12f)
                curveToRelative(0f, 5.697f, 4.619f, 10.316f, 10.316f, 10.316f)
                curveToRelative(5.697f, 0f, 10.316f, -4.619f, 10.316f, -10.316f)
                close()
            }
        }.build()
        return _Known!!
    }

@Suppress("ObjectPropertyName")
private var _Known: ImageVector? = null
