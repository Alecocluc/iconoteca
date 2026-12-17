package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnOneThirdRight20: ImageVector
    get() {
        if (_LayoutColumnOneThirdRight20 != null) {
            return _LayoutColumnOneThirdRight20!!
        }
        _LayoutColumnOneThirdRight20 = ImageVector.Builder(
            name = "LayoutColumnOneThirdRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 17f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(14f)
                close()
                moveTo(12f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutColumnOneThirdRight20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnOneThirdRight20: ImageVector? = null
