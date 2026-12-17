package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HardDrive20: ImageVector
    get() {
        if (_HardDrive20 != null) {
            return _HardDrive20!!
        }
        _HardDrive20 = ImageVector.Builder(
            name = "HardDrive20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 10f)
                curveToRelative(-0.59f, 0f, -1.14f, 0.17f, -1.6f, 0.46f)
                lineToRelative(2.25f, -5.25f)
                arcTo(2f, 2f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(7.1f)
                curveToRelative(0.75f, 0f, 1.43f, 0.41f, 1.77f, 1.09f)
                curveToRelative(0.54f, 1.1f, 1.53f, 3.2f, 2.33f, 5.43f)
                arcTo(2.99f, 2.99f, 0f, false, false, 16f, 10f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3.99f)
                arcTo(2f, 2f, 0f, false, true, 2f, 14f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-0.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _HardDrive20!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive20: ImageVector? = null
