package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataTrending48: ImageVector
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
                moveTo(7.5f, 6f)
                curveTo(8.33f, 6f, 9f, 6.67f, 9f, 7.5f)
                verticalLineToRelative(28f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(28f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-28f)
                arcTo(6.5f, 6.5f, 0f, false, true, 6f, 35.5f)
                verticalLineToRelative(-28f)
                curveTo(6f, 6.67f, 6.67f, 6f, 7.5f, 6f)
                close()
                moveTo(38f, 17.12f)
                verticalLineToRelative(6.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, -1.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(6.38f)
                lineToRelative(-8.43f, 8.43f)
                lineToRelative(-4.44f, -4.04f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.04f, 0.02f)
                lineToRelative(-8.5f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.06f, 2.18f)
                lineToRelative(7.49f, -7.05f)
                lineToRelative(4.47f, 4.07f)
                curveToRelative(0.6f, 0.54f, 1.5f, 0.52f, 2.07f, -0.05f)
                lineTo(38f, 17.12f)
                close()
            }
        }.build()
        return _DataTrending48!!
    }

@Suppress("ObjectPropertyName")
private var _DataTrending48: ImageVector? = null
