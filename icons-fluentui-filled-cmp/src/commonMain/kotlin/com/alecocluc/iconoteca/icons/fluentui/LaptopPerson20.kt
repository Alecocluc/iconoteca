package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopPerson20: ImageVector
    get() {
        if (_LaptopPerson20 != null) {
            return _LaptopPerson20!!
        }
        _LaptopPerson20 = ImageVector.Builder(
            name = "LaptopPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 14f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 16.75f, 12f, 15.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-6.45f, 1f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.01f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8.55f)
                close()
                moveTo(15f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.4f)
                arcToRelative(3f, 3f, 0f, false, false, -3.73f, 4.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.77f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(0.5f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _LaptopPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopPerson20: ImageVector? = null
