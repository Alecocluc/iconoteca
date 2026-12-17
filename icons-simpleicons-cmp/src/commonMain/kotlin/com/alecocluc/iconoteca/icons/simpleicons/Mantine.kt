package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mantine: ImageVector
    get() {
        if (_Mantine != null) {
            return _Mantine!!
        }
        _Mantine = ImageVector.Builder(
            name = "Mantine",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.377f, 0f, 0f, 5.377f, 0f, 12f)
                reflectiveCurveToRelative(5.377f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.377f, 12f, -12f)
                reflectiveCurveTo(18.623f, 0f, 12f, 0f)
                close()
                moveToRelative(-1.613f, 6.15f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.59f, 0.176f)
                curveToRelative(0.43f, 0.317f, 0.825f, 0.68f, 1.177f, 1.082f)
                horizontalLineToRelative(2.588f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.912f, 0.906f)
                arcToRelative(0.909f, 0.909f, 0f, false, true, -0.912f, 0.907f)
                horizontalLineToRelative(-1.43f)
                curveToRelative(0.4f, 0.908f, 0.604f, 1.889f, 0.602f, 2.88f)
                arcToRelative(7.133f, 7.133f, 0f, false, true, -0.601f, 2.883f)
                horizontalLineToRelative(1.427f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.914f, 0.907f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, -0.914f, 0.906f)
                horizontalLineToRelative(-2.588f)
                arcToRelative(7.399f, 7.399f, 0f, false, true, -1.175f, 1.082f)
                arcToRelative(0.919f, 0.919f, 0f, false, true, -1.28f, -0.19f)
                arcToRelative(0.904f, 0.904f, 0f, false, true, 0.191f, -1.268f)
                arcToRelative(5.322f, 5.322f, 0f, false, false, 2.2f, -4.32f)
                curveToRelative(0f, -1.715f, -0.801f, -3.29f, -2.2f, -4.32f)
                arcToRelative(0.906f, 0.906f, 0f, false, true, -0.191f, -1.268f)
                horizontalLineTo(9.7f)
                arcToRelative(0.916f, 0.916f, 0f, false, true, 0.688f, -0.363f)
                close()
                moveToRelative(-0.778f, 4.295f)
                arcToRelative(1.36f, 1.36f, 0f, false, true, 1.354f, 1.354f)
                verticalLineToRelative(0.033f)
                arcToRelative(1.36f, 1.36f, 0f, false, true, -1.354f, 1.32f)
                arcToRelative(1.36f, 1.36f, 0f, false, true, -1.353f, -1.32f)
                verticalLineToRelative(-0.033f)
                arcToRelative(1.36f, 1.36f, 0f, false, true, 1.353f, -1.354f)
                close()
            }
        }.build()
        return _Mantine!!
    }

@Suppress("ObjectPropertyName")
private var _Mantine: ImageVector? = null
