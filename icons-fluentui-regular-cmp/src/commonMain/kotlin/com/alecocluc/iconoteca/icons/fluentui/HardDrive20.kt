package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HardDrive20: ImageVector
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
                moveTo(2f, 12f)
                curveToRelative(0f, -0.4f, 0.08f, -0.8f, 0.24f, -1.16f)
                lineToRelative(2.41f, -5.63f)
                arcTo(2f, 2f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(7.1f)
                curveToRelative(0.75f, 0f, 1.43f, 0.41f, 1.77f, 1.09f)
                arcToRelative(54.93f, 54.93f, 0f, false, true, 2.45f, 5.77f)
                curveToRelative(0.13f, 0.37f, 0.19f, 0.76f, 0.19f, 1.14f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(11.6f, -7f)
                horizontalLineTo(6.48f)
                arcToRelative(1f, 1f, 0f, false, false, -0.92f, 0.6f)
                lineToRelative(-1.9f, 4.43f)
                lineTo(4f, 10f)
                horizontalLineToRelative(12f)
                curveToRelative(0.15f, 0f, 0.3f, 0.02f, 0.45f, 0.05f)
                arcToRelative(57.18f, 57.18f, 0f, false, false, -2f, -4.52f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, -0.86f, -0.53f)
                close()
                moveTo(16f, 15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-1.25f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _HardDrive20!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive20: ImageVector? = null
