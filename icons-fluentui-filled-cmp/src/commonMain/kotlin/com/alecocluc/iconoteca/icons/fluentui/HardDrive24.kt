package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HardDrive24: ImageVector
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
                moveTo(7.44f, 4f)
                curveToRelative(-0.86f, 0f, -1.65f, 0.5f, -2.02f, 1.27f)
                lineToRelative(-2.7f, 5.55f)
                curveToRelative(0.47f, -0.2f, 0.99f, -0.32f, 1.53f, -0.32f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.54f, 0f, 1.06f, 0.11f, 1.52f, 0.32f)
                lineToRelative(-2.69f, -5.55f)
                arcTo(2.25f, 2.25f, 0f, false, false, 16.56f, 4f)
                horizontalLineTo(7.44f)
                close()
                moveToRelative(12.31f, 8f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 19f, 2f, 18f, 2f, 16.75f)
                verticalLineToRelative(-2.5f)
                curveTo(2f, 13.01f, 3f, 12f, 4.25f, 12f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(-1.25f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _HardDrive24!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive24: ImageVector? = null
