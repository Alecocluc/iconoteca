package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLandscapeSplit24: ImageVector
    get() {
        if (_DocumentLandscapeSplit24 != null) {
            return _DocumentLandscapeSplit24!!
        }
        _DocumentLandscapeSplit24 = ImageVector.Builder(
            name = "DocumentLandscapeSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(4f)
                close()
                moveTo(12f, 20f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(4f, -9.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _DocumentLandscapeSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLandscapeSplit24: ImageVector? = null
