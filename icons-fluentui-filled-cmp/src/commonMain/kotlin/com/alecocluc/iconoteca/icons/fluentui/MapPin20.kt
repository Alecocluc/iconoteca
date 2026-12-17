package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MapPin20: ImageVector
    get() {
        if (_MapPin20 != null) {
            return _MapPin20!!
        }
        _MapPin20 = ImageVector.Builder(
            name = "MapPin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.3f)
                curveToRelative(0.63f, 0f, 1.2f, 0.39f, 1.41f, 0.97f)
                lineToRelative(2.25f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.4f, 2.03f)
                horizontalLineTo(3.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.4f, -2.03f)
                lineToRelative(2.25f, -6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.19f, 9f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.5f, 4.95f)
                verticalLineToRelative(6.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6.95f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _MapPin20!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin20: ImageVector? = null
