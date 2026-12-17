package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OpenFolder48: ImageVector
    get() {
        if (_OpenFolder48 != null) {
            return _OpenFolder48!!
        }
        _OpenFolder48 = ImageVector.Builder(
            name = "OpenFolder48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.75f, 24f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -4f, -3.25f, -7.25f, -7.25f, -7.25f)
                horizontalLineToRelative(-21.5f)
                curveTo(9.25f, 6f, 6f, 9.25f, 6f, 13.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 4f, 3.25f, 7.25f, 7.25f, 7.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.75f, -4.75f)
                verticalLineToRelative(-21.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, -4.75f)
                horizontalLineToRelative(21.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, 4.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                close()
                moveToRelative(-21.5f, -6f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(22.27f)
                lineToRelative(15.37f, 15.36f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, -1.76f)
                lineTo(22.27f, 20.5f)
                horizontalLineToRelative(10.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                close()
            }
        }.build()
        return _OpenFolder48!!
    }

@Suppress("ObjectPropertyName")
private var _OpenFolder48: ImageVector? = null
