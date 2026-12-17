package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HardDrive32: ImageVector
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
                moveTo(6.98f, 6.8f)
                arcTo(3.25f, 3.25f, 0f, false, true, 9.9f, 5f)
                horizontalLineToRelative(12.22f)
                curveToRelative(1.23f, 0f, 2.36f, 0.7f, 2.9f, 1.8f)
                lineToRelative(4.54f, 9.07f)
                curveToRelative(0.3f, 0.59f, 0.45f, 1.24f, 0.45f, 1.9f)
                verticalLineToRelative(4.98f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 22.75f)
                verticalLineToRelative(-4.98f)
                curveToRelative(0f, -0.66f, 0.15f, -1.31f, 0.45f, -1.9f)
                lineTo(6.98f, 6.8f)
                close()
                moveToRelative(16.25f, 0.9f)
                curveToRelative(-0.21f, -0.43f, -0.65f, -0.7f, -1.12f, -0.7f)
                horizontalLineTo(9.89f)
                curveToRelative(-0.47f, 0f, -0.9f, 0.27f, -1.12f, 0.7f)
                lineTo(5.12f, 15f)
                horizontalLineTo(26.88f)
                lineToRelative(-3.65f, -7.3f)
                close()
                moveTo(4f, 18.24f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 17f, 4f, 17.56f, 4f, 18.25f)
                close()
                moveToRelative(20.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _HardDrive32!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive32: ImageVector? = null
