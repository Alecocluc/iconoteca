package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pipeline20: ImageVector
    get() {
        if (_Pipeline20 != null) {
            return _Pipeline20!!
        }
        _Pipeline20 = ImageVector.Builder(
            name = "Pipeline20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(13f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveTo(14f, 14f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _Pipeline20!!
    }

@Suppress("ObjectPropertyName")
private var _Pipeline20: ImageVector? = null
