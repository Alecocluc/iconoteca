package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopMultiple24: ImageVector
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
                curveToRelative(0.3f, -0.87f, 1.14f, -1.5f, 2.12f, -1.5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.98f, -0.63f, 1.81f, -1.5f, 2.12f)
                verticalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.25f, 5f)
                horizontalLineTo(6.63f)
                close()
                moveTo(4f, 8.25f)
                curveTo(4f, 7.01f, 5f, 6f, 6.25f, 6f)
                horizontalLineToRelative(10.5f)
                curveTo(17.99f, 6f, 19f, 7f, 19f, 8.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 17f, 4f, 16f, 4f, 14.75f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(-3.5f, 11f)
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
