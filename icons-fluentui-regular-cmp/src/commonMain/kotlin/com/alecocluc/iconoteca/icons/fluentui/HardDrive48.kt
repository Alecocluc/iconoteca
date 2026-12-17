package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HardDrive48: ImageVector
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
                moveTo(11.3f, 11.37f)
                arcTo(4.25f, 4.25f, 0f, false, true, 15.12f, 9f)
                horizontalLineToRelative(17.76f)
                curveToRelative(1.62f, 0f, 3.1f, 0.92f, 3.82f, 2.37f)
                lineToRelative(6.66f, 13.53f)
                lineToRelative(0.2f, 0.48f)
                curveToRelative(0.28f, 0.57f, 0.44f, 1.2f, 0.44f, 1.87f)
                verticalLineToRelative(7.5f)
                curveTo(44f, 37.1f, 42.1f, 39f, 39.75f, 39f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 34.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.67f, 0.16f, -1.3f, 0.43f, -1.87f)
                lineToRelative(0.21f, -0.48f)
                lineToRelative(6.66f, -13.53f)
                close()
                moveToRelative(23.15f, 1.1f)
                curveToRelative(-0.3f, -0.6f, -0.9f, -0.97f, -1.57f, -0.97f)
                horizontalLineTo(15.12f)
                curveToRelative(-0.67f, 0f, -1.28f, 0.38f, -1.57f, 0.98f)
                lineTo(8.37f, 23f)
                horizontalLineToRelative(31.26f)
                lineToRelative(-5.18f, -10.52f)
                close()
                moveTo(6.72f, 26.4f)
                curveToRelative(-0.15f, 0.4f, -0.22f, 0.83f, -0.22f, 1.26f)
                verticalLineToRelative(7.09f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.09f)
                curveToRelative(0f, -0.43f, -0.07f, -0.85f, -0.22f, -1.26f)
                curveToRelative(-0.3f, -0.54f, -0.87f, -0.9f, -1.53f, -0.9f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.66f, 0f, -1.23f, 0.36f, -1.53f, 0.9f)
                close()
                moveTo(36f, 33f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _HardDrive48!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive48: ImageVector? = null
