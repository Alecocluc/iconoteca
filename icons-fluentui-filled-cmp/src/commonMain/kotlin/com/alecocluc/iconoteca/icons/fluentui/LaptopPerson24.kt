package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopPerson24: ImageVector
    get() {
        if (_LaptopPerson24 != null) {
            return _LaptopPerson24!!
        }
        _LaptopPerson24 = ImageVector.Builder(
            name = "LaptopPerson24",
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
                verticalLineToRelative(4.09f)
                arcTo(3.5f, 3.5f, 0f, false, false, 16.05f, 16f)
                horizontalLineToRelative(-9.8f)
                curveTo(5.01f, 16f, 4f, 15f, 4f, 13.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(9f, 12.52f)
                curveToRelative(0f, -0.46f, 0.11f, -0.89f, 0.3f, -1.27f)
                horizontalLineTo(2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(13f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -0.13f)
                verticalLineToRelative(-0.1f)
                close()
                moveToRelative(8f, -5.27f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 20.44f, 14f, 18.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _LaptopPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopPerson24: ImageVector? = null
