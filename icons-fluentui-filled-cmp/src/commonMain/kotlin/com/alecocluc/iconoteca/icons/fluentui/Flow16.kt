package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flow16: ImageVector
    get() {
        if (_Flow16 != null) {
            return _Flow16!!
        }
        _Flow16 = ImageVector.Builder(
            name = "Flow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.05f, 6f)
                horizontalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(0.55f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.55f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _Flow16!!
    }

@Suppress("ObjectPropertyName")
private var _Flow16: ImageVector? = null
