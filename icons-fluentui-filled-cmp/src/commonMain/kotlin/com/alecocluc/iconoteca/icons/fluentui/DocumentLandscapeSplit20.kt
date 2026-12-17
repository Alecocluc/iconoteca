package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLandscapeSplit20: ImageVector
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
                moveTo(12f, 8.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12f, 8.5f)
                close()
                moveTo(9f, 16f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(4f, -7.5f)
                verticalLineTo(4.06f)
                curveToRelative(0.24f, 0.07f, 0.47f, 0.2f, 0.65f, 0.38f)
                lineToRelative(3.91f, 3.91f)
                curveToRelative(0.18f, 0.18f, 0.31f, 0.4f, 0.38f, 0.65f)
                horizontalLineTo(13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentLandscapeSplit20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLandscapeSplit20: ImageVector? = null
