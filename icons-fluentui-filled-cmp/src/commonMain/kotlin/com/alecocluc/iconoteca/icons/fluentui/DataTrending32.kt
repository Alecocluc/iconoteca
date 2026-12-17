package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataTrending32: ImageVector
    get() {
        if (_DataTrending32 != null) {
            return _DataTrending32!!
        }
        _DataTrending32 = ImageVector.Builder(
            name = "DataTrending32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(20.5f)
                curveTo(3f, 27.1f, 4.9f, 29f, 7.25f, 29f)
                horizontalLineToRelative(20.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(7.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(4.25f)
                close()
                moveTo(20.25f, 6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.98f)
                lineToRelative(-5.73f, 5.73f)
                lineToRelative(-3.12f, -3.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-6.25f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(5.37f, -5.36f)
                lineToRelative(3.12f, 3.11f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(6.62f, -6.6f)
                verticalLineToRelative(3.97f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _DataTrending32!!
    }

@Suppress("ObjectPropertyName")
private var _DataTrending32: ImageVector? = null
