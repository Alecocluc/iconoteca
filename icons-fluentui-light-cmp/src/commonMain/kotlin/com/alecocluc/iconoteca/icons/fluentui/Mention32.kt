package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Mention32: ImageVector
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
                arcToRelative(14f, 14f, 0f, false, true, 13.98f, 14.62f)
                verticalLineToRelative(0.23f)
                lineToRelative(-0.01f, 0.06f)
                verticalLineToRelative(0.02f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -1.31f, 4.23f)
                arcTo(3.89f, 3.89f, 0f, false, true, 25.5f, 23f)
                curveToRelative(-1.2f, 0f, -2.34f, -0.65f, -3.16f, -1.84f)
                curveToRelative(-0.4f, -0.59f, -0.74f, -1.3f, -0.97f, -2.16f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -5.87f, 4f)
                curveTo(11.87f, 23f, 9f, 19.83f, 9f, 16f)
                reflectiveCurveToRelative(2.87f, -7f, 6.5f, -7f)
                arcToRelative(6.39f, 6.39f, 0f, false, true, 5.5f, 3.27f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(16f)
                curveToRelative(0f, 2.1f, 0.48f, 3.61f, 1.16f, 4.59f)
                curveToRelative(0.68f, 0.97f, 1.53f, 1.4f, 2.34f, 1.4f)
                curveToRelative(0.8f, 0f, 1.66f, -0.43f, 2.34f, -1.4f)
                curveToRelative(0.68f, -0.98f, 1.16f, -2.5f, 1.16f, -4.59f)
                verticalLineToRelative(-0.01f)
                arcToRelative(13f, 13f, 0f, true, false, -8.12f, 12.06f)
                curveToRelative(0.2f, -0.08f, 0.42f, -0.04f, 0.57f, 0.11f)
                curveToRelative(0.24f, 0.25f, 0.17f, 0.67f, -0.16f, 0.8f)
                arcTo(14f, 14f, 0f, true, true, 16f, 2f)
                close()
                moveToRelative(-0.5f, 8f)
                curveToRelative(-3f, 0f, -5.5f, 2.65f, -5.5f, 6f)
                reflectiveCurveToRelative(2.5f, 6f, 5.5f, 6f)
                reflectiveCurveToRelative(5.5f, -2.65f, 5.5f, -6f)
                reflectiveCurveToRelative(-2.5f, -6f, -5.5f, -6f)
                close()
            }
        }.build()
        return _Mention32!!
    }

@Suppress("ObjectPropertyName")
private var _Mention32: ImageVector? = null
