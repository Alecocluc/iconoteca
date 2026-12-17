package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HardDrive28: ImageVector
    get() {
        if (_HardDrive28 != null) {
            return _HardDrive28!!
        }
        _HardDrive28 = ImageVector.Builder(
            name = "HardDrive28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.53f, 6.44f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8.95f, 5f)
                horizontalLineToRelative(10.1f)
                curveToRelative(1.02f, 0f, 1.95f, 0.55f, 2.43f, 1.44f)
                lineToRelative(3.46f, 6.41f)
                arcToRelative(4.24f, 4.24f, 0f, false, false, -1.69f, -0.35f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.6f, 0f, -1.17f, 0.12f, -1.68f, 0.35f)
                lineToRelative(3.46f, -6.4f)
                close()
                moveTo(23.25f, 23f)
                arcTo(2.75f, 2.75f, 0f, false, false, 26f, 20.25f)
                verticalLineToRelative(-3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 14f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 16.75f)
                verticalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 23f)
                horizontalLineToRelative(18.5f)
                close()
                moveToRelative(-3f, -4.5f)
                curveToRelative(0f, -0.69f, 0.55f, -1.24f, 1.24f, -1.25f)
                horizontalLineToRelative(0.02f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.26f, 1.25f)
                close()
            }
        }.build()
        return _HardDrive28!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive28: ImageVector? = null
