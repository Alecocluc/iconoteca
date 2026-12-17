package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WorkIq32: ImageVector
    get() {
        if (_WorkIq32 != null) {
            return _WorkIq32!!
        }
        _WorkIq32 = ImageVector.Builder(
            name = "WorkIq32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                arcToRelative(9f, 9f, 0f, false, true, -5f, 8.06f)
                verticalLineToRelative(0.44f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, -5.23f)
                curveToRelative(-0.64f, 0.15f, -1.31f, 0.23f, -2f, 0.23f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 5.5f, -5.5f)
                verticalLineToRelative(2.24f)
                arcTo(6.99f, 6.99f, 0f, false, false, 28f, 17f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(0.75f)
                curveTo(4f, 20.1f, 5.9f, 22f, 8.25f, 22f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 2f, 17.75f)
                verticalLineTo(17f)
                arcTo(14f, 14f, 0f, false, true, 16f, 3f)
                close()
                moveToRelative(3.5f, 14f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineTo(21f)
                arcToRelative(7f, 7f, 0f, false, false, 2f, -0.3f)
                verticalLineToRelative(-3.2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                close()
            }
        }.build()
        return _WorkIq32!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq32: ImageVector? = null
