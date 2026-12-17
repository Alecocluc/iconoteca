package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationAdd16: ImageVector
    get() {
        if (_LocationAdd16 != null) {
            return _LocationAdd16!!
        }
        _LocationAdd16 = ImageVector.Builder(
            name = "LocationAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.16f, 14.54f)
                curveTo(10.9f, 13.01f, 14f, 9.88f, 14f, 7f)
                arcTo(6f, 6f, 0f, false, false, 2f, 7f)
                curveToRelative(0f, 2.88f, 3.1f, 6.01f, 4.84f, 7.54f)
                curveToRelative(0.67f, 0.6f, 1.65f, 0.6f, 2.32f, 0f)
                close()
                moveTo(8f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _LocationAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAdd16: ImageVector? = null
