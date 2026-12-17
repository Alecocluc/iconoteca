package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLandscapeSplit20: ImageVector
    get() {
        if (_DocumentLandscapeSplit20 != null) {
            return _DocumentLandscapeSplit20!!
        }
        _DocumentLandscapeSplit20 = ImageVector.Builder(
            name = "DocumentLandscapeSplit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.59f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-6f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(4f)
                close()
                moveTo(9f, 5f)
                verticalLineToRelative(10f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(4f, 3.5f)
                verticalLineTo(5.2f)
                lineTo(16.8f, 9f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentLandscapeSplit20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLandscapeSplit20: ImageVector? = null
