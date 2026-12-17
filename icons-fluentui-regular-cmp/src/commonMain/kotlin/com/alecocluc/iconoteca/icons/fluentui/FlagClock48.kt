package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagClock48: ImageVector
    get() {
        if (_FlagClock48 != null) {
            return _FlagClock48!!
        }
        _FlagClock48 = ImageVector.Builder(
            name = "FlagClock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7.25f)
                curveTo(7.5f, 6.56f, 8.06f, 6f, 8.75f, 6f)
                horizontalLineToRelative(32.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1f, 1.99f)
                lineTo(33.8f, 19.5f)
                lineToRelative(1.85f, 2.52f)
                arcToRelative(13.32f, 13.32f, 0f, false, false, -2.96f, 0.19f)
                lineToRelative(-1.45f, -1.97f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.48f)
                lineTo(38.78f, 8.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(12.8f)
                curveToRelative(-0.3f, 0.8f, -0.51f, 1.64f, -0.65f, 2.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.25f)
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
        return _FlagClock48!!
    }

@Suppress("ObjectPropertyName")
private var _FlagClock48: ImageVector? = null
