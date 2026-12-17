package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataTrending48: ImageVector
    get() {
        if (_DataTrending48 != null) {
            return _DataTrending48!!
        }
        _DataTrending48 = ImageVector.Builder(
            name = "DataTrending48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(28.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(28.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-28.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(19.5f, 6f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(10f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(10f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-6.98f)
                lineTo(27.88f, 26.38f)
                curveToRelative(-0.47f, 0.48f, -1.23f, 0.5f, -1.72f, 0.04f)
                lineToRelative(-4.62f, -4.2f)
                lineToRelative(-7.4f, 7.41f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, -1.76f)
                lineToRelative(8.25f, -8.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.72f, -0.04f)
                lineToRelative(4.62f, 4.2f)
                lineToRelative(9.27f, -9.28f)
                horizontalLineToRelative(-6.98f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _DataTrending48!!
    }

@Suppress("ObjectPropertyName")
private var _DataTrending48: ImageVector? = null
