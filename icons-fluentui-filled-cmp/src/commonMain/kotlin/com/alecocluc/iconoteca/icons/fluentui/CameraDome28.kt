package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraDome28: ImageVector
    get() {
        if (_CameraDome28 != null) {
            return _CameraDome28!!
        }
        _CameraDome28 = ImageVector.Builder(
            name = "CameraDome28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.75f)
                curveTo(2f, 3.78f, 2.78f, 3f, 3.75f, 3f)
                horizontalLineToRelative(20.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 6.5f, 2f, 5.72f, 2f, 4.75f)
                close()
                moveTo(9f, 16.5f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveToRelative(5f, 3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveTo(3f, 8f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(7f)
                arcToRelative(11f, 11f, 0f, false, true, -22f, 0f)
                verticalLineTo(8f)
                close()
                moveToRelative(4.5f, 8.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -13f, 0f)
                close()
            }
        }.build()
        return _CameraDome28!!
    }

@Suppress("ObjectPropertyName")
private var _CameraDome28: ImageVector? = null
