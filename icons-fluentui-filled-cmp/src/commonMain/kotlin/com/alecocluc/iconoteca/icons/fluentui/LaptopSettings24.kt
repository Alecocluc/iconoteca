package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopSettings24: ImageVector
    get() {
        if (_LaptopSettings24 != null) {
            return _LaptopSettings24!!
        }
        _LaptopSettings24 = ImageVector.Builder(
            name = "LaptopSettings24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(4.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -8.98f, 5.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 16f, 4f, 15f, 4f, 13.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(11.5f, 19f)
                curveToRelative(-0.2f, -0.47f, -0.34f, -0.98f, -0.42f, -1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.75f)
                close()
                moveToRelative(2.78f, -6.02f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 2.5f)
                lineToRelative(-0.59f, 0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, 1.8f)
                lineToRelative(0.55f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 2.51f)
                lineToRelative(-0.19f, 0.64f)
                curveToRelative(0.44f, 0.38f, 0.94f, 0.7f, 1.49f, 0.92f)
                lineToRelative(0.49f, -0.52f)
                arcToRelative(2f, 2f, 0f, false, true, 2.9f, 0f)
                lineToRelative(0.5f, 0.52f)
                arcToRelative(5.28f, 5.28f, 0f, false, false, 1.48f, -0.91f)
                lineToRelative(-0.2f, -0.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.5f)
                lineToRelative(0.59f, -0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, -0.01f, -1.8f)
                lineToRelative(-0.54f, -0.13f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -2.51f)
                lineToRelative(0.19f, -0.63f)
                curveToRelative(-0.44f, -0.39f, -0.94f, -0.7f, -1.49f, -0.93f)
                lineToRelative(-0.49f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, true, -2.9f, 0f)
                lineToRelative(-0.5f, -0.52f)
                curveToRelative(-0.54f, 0.22f, -1.04f, 0.53f, -1.48f, 0.9f)
                lineToRelative(0.2f, 0.7f)
                close()
                moveTo(17.5f, 18f)
                curveToRelative(-0.8f, 0f, -1.45f, -0.67f, -1.45f, -1.5f)
                reflectiveCurveTo(16.7f, 15f, 17.5f, 15f)
                curveToRelative(0.8f, 0f, 1.45f, 0.67f, 1.45f, 1.5f)
                reflectiveCurveTo(18.3f, 18f, 17.5f, 18f)
                close()
            }
        }.build()
        return _LaptopSettings24!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopSettings24: ImageVector? = null
