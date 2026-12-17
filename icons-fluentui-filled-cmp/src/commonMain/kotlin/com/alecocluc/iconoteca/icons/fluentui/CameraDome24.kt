package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraDome24: ImageVector
    get() {
        if (_CameraDome24 != null) {
            return _CameraDome24!!
        }
        _CameraDome24 = ImageVector.Builder(
            name = "CameraDome24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.75f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 5.5f, 2f, 4.72f, 2f, 3.75f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(2.5f, -4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(3f, 7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(6f)
                arcToRelative(9f, 9f, 0f, true, true, -18f, 0f)
                verticalLineTo(7f)
                close()
                moveToRelative(9f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
            }
        }.build()
        return _CameraDome24!!
    }

@Suppress("ObjectPropertyName")
private var _CameraDome24: ImageVector? = null
