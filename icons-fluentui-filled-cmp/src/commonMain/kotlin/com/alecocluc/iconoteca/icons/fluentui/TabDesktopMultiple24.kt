package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultiple24: ImageVector
    get() {
        if (_TabDesktopMultiple24 != null) {
            return _TabDesktopMultiple24!!
        }
        _TabDesktopMultiple24 = ImageVector.Builder(
            name = "TabDesktopMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 6f)
                curveToRelative(1.68f, 0.14f, 3f, 1.54f, 3f, 3.25f)
                verticalLineToRelative(8f)
                arcTo(4.75f, 4.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3f)
                horizontalLineToRelative(8.74f)
                curveTo(17.1f, 19f, 19f, 17.1f, 19f, 14.75f)
                verticalLineTo(6.01f)
                close()
                moveTo(5.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 16.55f, 3.46f, 18f, 5.25f, 18f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-7.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(2f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(5.5f, 4f)
                horizontalLineTo(18f)
                verticalLineToRelative(-0.75f)
                curveTo(18f, 3.45f, 16.54f, 2f, 14.75f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _TabDesktopMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultiple24: ImageVector? = null
