package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopImage24: ImageVector
    get() {
        if (_TabDesktopImage24 != null) {
            return _TabDesktopImage24!!
        }
        _TabDesktopImage24 = ImageVector.Builder(
            name = "TabDesktopImage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(4.79f)
                curveToRelative(0.45f, -0.27f, 0.96f, -0.44f, 1.5f, -0.5f)
                verticalLineTo(5.74f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.25f)
                curveTo(11f, 6.99f, 12f, 8f, 13.25f, 8f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-4.28f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.5f, 1.5f)
                horizontalLineToRelative(4.78f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(5.75f)
                close()
                moveTo(19.5f, 6.5f)
                horizontalLineToRelative(-6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(5.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(0.75f)
                close()
                moveTo(5f, 11f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.56f, 0.15f, 1.08f, 0.42f, 1.52f)
                lineToRelative(3.49f, -3.49f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(0.26f, -0.45f, 0.41f, -0.97f, 0.41f, -1.53f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, 11f)
                curveToRelative(-0.56f, 0f, -1.08f, -0.15f, -1.52f, -0.42f)
                lineToRelative(3.49f, -3.49f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(-0.45f, 0.26f, -0.97f, 0.41f, -1.53f, 0.41f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5f, -7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _TabDesktopImage24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopImage24: ImageVector? = null
