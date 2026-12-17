package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwo20: ImageVector
    get() {
        if (_LayoutRowTwo20 != null) {
            return _LayoutRowTwo20!!
        }
        _LayoutRowTwo20 = ImageVector.Builder(
            name = "LayoutRowTwo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutRowTwo20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwo20: ImageVector? = null
