package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HardDrive16: ImageVector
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
                moveTo(12.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-1f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(1.06f, -0.77f)
                lineToRelative(-1.68f, -3.5f)
                verticalLineToRelative(-0.01f)
                arcTo(1.23f, 1.23f, 0f, false, false, 10.75f, 3f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -1.13f, 0.72f)
                lineTo(2.44f, 7.24f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 7f)
                horizontalLineToRelative(9f)
                curveToRelative(0.38f, 0f, 0.74f, 0.08f, 1.06f, 0.23f)
                close()
                moveTo(12f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _HardDrive16!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive16: ImageVector? = null
