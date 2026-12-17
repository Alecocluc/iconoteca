package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopMultiple24: ImageVector
    get() {
        if (_LaptopMultiple24 != null) {
            return _LaptopMultiple24!!
        }
        _LaptopMultiple24 = ImageVector.Builder(
            name = "LaptopMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.63f, 5f)
                horizontalLineToRelative(10.62f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 7.75f)
                verticalLineToRelative(6.62f)
                curveToRelative(0.87f, -0.3f, 1.5f, -1.14f, 1.5f, -2.12f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -2.35f, -1.9f, -4.25f, -4.25f, -4.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.98f, 0f, -1.81f, 0.63f, -2.12f, 1.5f)
                close()
                moveToRelative(-0.38f, 1f)
                curveTo(5.01f, 6f, 4f, 7f, 4f, 8.25f)
                verticalLineToRelative(6.5f)
                curveTo(4f, 15.99f, 5f, 17f, 6.25f, 17f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveTo(19f, 7.01f, 18f, 6f, 16.75f, 6f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(-3.5f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _LaptopMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopMultiple24: ImageVector? = null
