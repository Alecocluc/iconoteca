package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopPerson48: ImageVector
    get() {
        if (_LaptopPerson48 != null) {
            return _LaptopPerson48!!
        }
        _LaptopPerson48 = ImageVector.Builder(
            name = "LaptopPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 8f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 12.25f)
                verticalLineToRelative(15.5f)
                curveTo(8f, 30.1f, 9.9f, 32f, 12.25f, 32f)
                horizontalLineTo(32.1f)
                arcToRelative(7f, 7f, 0f, false, true, -1.64f, -2.5f)
                horizontalLineTo(12.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-15.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.77f)
                curveToRelative(0.89f, 0.06f, 1.73f, 0.29f, 2.5f, 0.65f)
                verticalLineToRelative(-8.42f)
                curveTo(40f, 9.9f, 38.1f, 8f, 35.75f, 8f)
                horizontalLineToRelative(-23.5f)
                close()
                moveToRelative(-7f, 27.5f)
                horizontalLineToRelative(20.98f)
                arcTo(5f, 5f, 0f, false, false, 26f, 37f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, 0f, 0.33f, 0.02f, 0.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveTo(42f, 27f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(4f, 10.5f)
                curveToRelative(0f, 3.5f, -3.15f, 6.5f, -9f, 6.5f)
                reflectiveCurveToRelative(-9f, -3f, -9f, -6.5f)
                verticalLineTo(37f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _LaptopPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopPerson48: ImageVector? = null
