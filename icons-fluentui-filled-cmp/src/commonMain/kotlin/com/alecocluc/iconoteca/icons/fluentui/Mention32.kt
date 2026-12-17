package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention32: ImageVector
    get() {
        if (_Mention32 != null) {
            return _Mention32!!
        }
        _Mention32 = ImageVector.Builder(
            name = "Mention32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(0.01f)
                curveToRelative(0f, 4.23f, -2.3f, 7.01f, -5.25f, 7.01f)
                arcToRelative(4.81f, 4.81f, 0f, false, true, -4.2f, -2.62f)
                arcTo(6.28f, 6.28f, 0f, false, true, 15.5f, 23f)
                curveTo(11.8f, 23f, 9f, 19.76f, 9f, 16f)
                reflectiveCurveToRelative(2.8f, -7f, 6.5f, -7f)
                curveToRelative(1.53f, 0f, 2.91f, 0.56f, 4f, 1.48f)
                verticalLineToRelative(-0.23f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.46f, 1.71f, 4.52f, 2.75f, 4.52f)
                reflectiveCurveTo(27.5f, 19.46f, 27.5f, 16f)
                verticalLineToRelative(-0.01f)
                arcTo(11.5f, 11.5f, 0f, true, false, 19f, 27.1f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, 1.37f, 0.34f)
                curveToRelative(0.65f, 0.65f, 0.44f, 1.74f, -0.44f, 2f)
                arcTo(14f, 14f, 0f, true, true, 16f, 2f)
                close()
                moveToRelative(-0.5f, 9.5f)
                curveToRelative(-2.1f, 0f, -4f, 1.9f, -4f, 4.5f)
                reflectiveCurveToRelative(1.9f, 4.5f, 4f, 4.5f)
                reflectiveCurveToRelative(4f, -1.9f, 4f, -4.5f)
                reflectiveCurveToRelative(-1.9f, -4.5f, -4f, -4.5f)
                close()
            }
        }.build()
        return _Mention32!!
    }

@Suppress("ObjectPropertyName")
private var _Mention32: ImageVector? = null
