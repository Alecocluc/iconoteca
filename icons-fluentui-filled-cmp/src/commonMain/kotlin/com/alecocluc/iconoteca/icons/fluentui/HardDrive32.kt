package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HardDrive32: ImageVector
    get() {
        if (_HardDrive32 != null) {
            return _HardDrive32!!
        }
        _HardDrive32 = ImageVector.Builder(
            name = "HardDrive32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.9f, 5f)
                curveToRelative(-1.24f, 0f, -2.37f, 0.7f, -2.92f, 1.8f)
                lineToRelative(-3.81f, 7.63f)
                arcTo(5.23f, 5.23f, 0f, false, true, 5.25f, 14f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.74f, 0f, 1.44f, 0.15f, 2.08f, 0.43f)
                lineTo(25.02f, 6.8f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22.1f, 5f)
                horizontalLineTo(9.89f)
                close()
                moveTo(2f, 19.25f)
                verticalLineTo(19f)
                curveToRelative(0.14f, -1.68f, 1.54f, -3f, 3.25f, -3f)
                horizontalLineToRelative(21.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 30f, 19.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 22.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(23.5f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _HardDrive32!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive32: ImageVector? = null
