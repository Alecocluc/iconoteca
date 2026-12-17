package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopPerson48: ImageVector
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
                moveTo(8f, 12.25f)
                curveTo(8f, 9.9f, 9.9f, 8f, 12.25f, 8f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 8f, 40f, 9.9f, 40f, 12.25f)
                verticalLineToRelative(8.42f)
                arcTo(7f, 7f, 0f, false, false, 32.1f, 32f)
                horizontalLineTo(12.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 27.75f)
                verticalLineToRelative(-15.5f)
                close()
                moveTo(26f, 37f)
                arcToRelative(5f, 5f, 0f, false, true, 0.23f, -1.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(20.77f)
                arcToRelative(7.83f, 7.83f, 0f, false, true, -0.02f, -0.5f)
                verticalLineTo(37f)
                close()
                moveToRelative(16f, -10f)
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
