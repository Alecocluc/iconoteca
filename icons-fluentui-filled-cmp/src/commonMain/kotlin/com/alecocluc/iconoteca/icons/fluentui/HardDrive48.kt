package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HardDrive48: ImageVector
    get() {
        if (_HardDrive48 != null) {
            return _HardDrive48!!
        }
        _HardDrive48 = ImageVector.Builder(
            name = "HardDrive48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.12f, 9f)
                curveToRelative(-1.62f, 0f, -3.1f, 0.92f, -3.82f, 2.37f)
                lineTo(6.16f, 21.83f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, 2.09f, -0.33f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.73f, 0f, 1.44f, 0.12f, 2.1f, 0.33f)
                lineTo(36.7f, 11.37f)
                arcTo(4.25f, 4.25f, 0f, false, false, 32.88f, 9f)
                horizontalLineTo(15.12f)
                close()
                moveTo(4f, 28.25f)
                verticalLineToRelative(6.5f)
                curveTo(4f, 37.1f, 5.9f, 39f, 8.25f, 39f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 39f, 44f, 37.1f, 44f, 34.75f)
                verticalLineToRelative(-6.5f)
                curveTo(44f, 25.9f, 42.1f, 24f, 39.75f, 24f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 28.25f)
                close()
                moveToRelative(34.5f, 3.25f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _HardDrive48!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive48: ImageVector? = null
