package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Orchardcore: ImageVector
    get() {
        if (_Orchardcore != null) {
            return _Orchardcore!!
        }
        _Orchardcore = ImageVector.Builder(
            name = "Orchardcore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.629f, 0f, 12f, 0f)
                moveToRelative(0f, 21.69f)
                curveToRelative(-5.352f, 0f, -9.692f, -4.338f, -9.692f, -9.692f)
                curveToRelative(0f, -5.352f, 4.338f, -9.691f, 9.692f, -9.691f)
                curveToRelative(5.352f, 0f, 9.692f, 4.338f, 9.692f, 9.691f)
                arcTo(9.69f, 9.69f, 0f, false, true, 12f, 21.69f)
                moveToRelative(5.778f, -3.964f)
                arcToRelative(7.996f, 7.996f, 0f, false, true, 0f, -11.305f)
                arcToRelative(7.993f, 7.993f, 0f, false, true, 0f, 11.305f)
                moveToRelative(-3.212f, -3.211f)
                arcTo(7.994f, 7.994f, 0f, false, true, 6.572f, 6.52f)
                arcToRelative(7.996f, 7.996f, 0f, false, true, 7.994f, 7.994f)
                moveToRelative(-8.13f, 3.242f)
                arcToRelative(7.996f, 7.996f, 0f, false, true, 11.306f, 0f)
                arcToRelative(7.996f, 7.996f, 0f, false, true, -11.305f, 0f)
            }
        }.build()
        return _Orchardcore!!
    }

@Suppress("ObjectPropertyName")
private var _Orchardcore: ImageVector? = null
