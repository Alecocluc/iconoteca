package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrowUp16: ImageVector
    get() {
        if (_LocationArrowUp16 != null) {
            return _LocationArrowUp16!!
        }
        _LocationArrowUp16 = ImageVector.Builder(
            name = "LocationArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                curveToRelative(0f, 2.88f, -3.1f, 6.01f, -4.84f, 7.54f)
                curveToRelative(-0.67f, 0.6f, -1.65f, 0.6f, -2.32f, 0f)
                curveTo(5.1f, 13.01f, 2f, 9.88f, 2f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                close()
                moveToRelative(-7.65f, -0.15f)
                lineTo(7.5f, 5.71f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _LocationArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowUp16: ImageVector? = null
