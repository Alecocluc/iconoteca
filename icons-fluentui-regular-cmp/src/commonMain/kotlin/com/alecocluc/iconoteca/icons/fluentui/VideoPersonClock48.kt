package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonClock48: ImageVector
    get() {
        if (_VideoPersonClock48 != null) {
            return _VideoPersonClock48!!
        }
        _VideoPersonClock48 = ImageVector.Builder(
            name = "VideoPersonClock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 25f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0f, -2.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
                moveTo(4f, 10.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 7f)
                horizontalLineToRelative(32.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 44f, 10.75f)
                verticalLineToRelative(14.87f)
                curveToRelative(-0.75f, -0.72f, -1.6f, -1.36f, -2.5f, -1.88f)
                verticalLineTo(10.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(7.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(24.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(14f)
                verticalLineToRelative(-6.25f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(7.5f)
                arcToRelative(13f, 13f, 0f, false, false, -1.53f, 2.5f)
                horizontalLineToRelative(-5.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.25f)
                horizontalLineToRelative(5.59f)
                curveToRelative(0.1f, 0.86f, 0.28f, 1.7f, 0.54f, 2.5f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 35.25f)
                verticalLineToRelative(-24.5f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
        }.build()
        return _VideoPersonClock48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonClock48: ImageVector? = null
