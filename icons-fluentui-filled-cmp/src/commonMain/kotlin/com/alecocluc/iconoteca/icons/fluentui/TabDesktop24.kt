package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktop24: ImageVector
    get() {
        if (_TabDesktop24 != null) {
            return _TabDesktop24!!
        }
        _TabDesktop24 = ImageVector.Builder(
            name = "TabDesktop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-7.75f)
                curveTo(12.01f, 8f, 11f, 7f, 11f, 5.75f)
                verticalLineTo(3f)
                close()
                moveToRelative(10f, 3.5f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _TabDesktop24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktop24: ImageVector? = null
