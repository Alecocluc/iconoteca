package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwo20: ImageVector
    get() {
        if (_LayoutColumnTwo20 != null) {
            return _LayoutColumnTwo20!!
        }
        _LayoutColumnTwo20 = ImageVector.Builder(
            name = "LayoutColumnTwo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 17f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(-1f, -14f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutColumnTwo20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwo20: ImageVector? = null
