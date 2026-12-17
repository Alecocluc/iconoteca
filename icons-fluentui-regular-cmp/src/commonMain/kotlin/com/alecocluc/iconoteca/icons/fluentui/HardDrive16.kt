package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HardDrive16: ImageVector
    get() {
        if (_HardDrive16 != null) {
            return _HardDrive16!!
        }
        _HardDrive16 = ImageVector.Builder(
            name = "HardDrive16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 7.85f)
                lineTo(11.9f, 3.73f)
                verticalLineToRelative(-0.01f)
                arcTo(1.23f, 1.23f, 0f, false, false, 10.74f, 3f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -1.13f, 0.72f)
                lineTo(2.15f, 7.86f)
                curveToRelative(-0.1f, 0.2f, -0.15f, 0.43f, -0.15f, 0.65f)
                verticalLineToRelative(2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.22f, -0.05f, -0.44f, -0.15f, -0.65f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.24f, 0.24f, 0f, false, true, 0.23f, 0.14f)
                lineTo(12.34f, 7f)
                horizontalLineTo(3.66f)
                lineToRelative(1.36f, -2.86f)
                arcTo(0.24f, 0.24f, 0f, false, true, 5.25f, 4f)
                close()
                moveTo(13f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _HardDrive16!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive16: ImageVector? = null
