package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HardDrive24: ImageVector
    get() {
        if (_HardDrive24 != null) {
            return _HardDrive24!!
        }
        _HardDrive24 = ImageVector.Builder(
            name = "HardDrive24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.42f, 5.27f)
                arcTo(2.25f, 2.25f, 0f, false, true, 7.44f, 4f)
                horizontalLineToRelative(9.12f)
                curveToRelative(0.86f, 0f, 1.65f, 0.5f, 2.02f, 1.27f)
                lineToRelative(3.1f, 6.39f)
                curveToRelative(0.2f, 0.44f, 0.32f, 0.92f, 0.32f, 1.41f)
                verticalLineToRelative(3.68f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 19f, 2f, 18f, 2f, 16.75f)
                verticalLineToRelative(-3.68f)
                curveToRelative(0f, -0.49f, 0.11f, -0.97f, 0.32f, -1.41f)
                lineToRelative(3.1f, -6.39f)
                close()
                moveToRelative(11.81f, 0.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.67f, -0.42f)
                horizontalLineTo(7.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.67f, 0.42f)
                lineTo(4.3f, 11f)
                horizontalLineToRelative(15.38f)
                lineToRelative(-2.46f, -5.08f)
                close()
                moveTo(3.5f, 13.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveTo(18f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _HardDrive24!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive24: ImageVector? = null
