package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PersonSuport32: ImageVector
    get() {
        if (_PersonSuport32 != null) {
            return _PersonSuport32!!
        }
        _PersonSuport32 = ImageVector.Builder(
            name = "PersonSuport32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(9f, 9f, 0f, true, false, -10.83f, 8.81f)
                arcToRelative(2f, 2f, 0f, true, false, -0.15f, -1.06f)
                arcTo(8f, 8f, 0f, false, true, 8f, 11f)
                close()
                moveToRelative(8f, -5f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                curveToRelative(-0.73f, 0f, -1.4f, 0.26f, -1.91f, 0.69f)
                arcToRelative(6f, 6f, 0f, true, true, 3.82f, 0f)
                arcTo(2.99f, 2.99f, 0f, false, false, 16f, 16f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveToRelative(8.5f, 13f)
                horizontalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, -0.17f, -1f)
                horizontalLineToRelative(5.67f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(0.67f)
                curveTo(28f, 24.32f, 25.23f, 30f, 16f, 30f)
                reflectiveCurveTo(4f, 24.32f, 4f, 22.17f)
                verticalLineToRelative(-0.67f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(1.36f)
                curveToRelative(0.35f, 0.36f, 0.73f, 0.7f, 1.14f, 1f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 21.5f)
                verticalLineToRelative(0.67f)
                curveTo(5f, 23.68f, 7.23f, 29f, 16f, 29f)
                reflectiveCurveToRelative(11f, -5.32f, 11f, -6.83f)
                verticalLineToRelative(-0.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                close()
            }
        }.build()
        return _PersonSuport32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSuport32: ImageVector? = null
