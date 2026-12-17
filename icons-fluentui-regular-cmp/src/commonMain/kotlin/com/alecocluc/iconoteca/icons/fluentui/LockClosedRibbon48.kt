package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedRibbon48: ImageVector
    get() {
        if (_LockClosedRibbon48 != null) {
            return _LockClosedRibbon48!!
        }
        _LockClosedRibbon48 = ImageVector.Builder(
            name = "LockClosedRibbon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42f, 46f)
                arcToRelative(1f, 1f, 0f, false, true, -1.59f, 0.8f)
                lineToRelative(-3.91f, -2.84f)
                lineToRelative(-3.91f, 2.84f)
                arcTo(1f, 1f, 0f, false, true, 31f, 46f)
                verticalLineToRelative(-5.75f)
                arcToRelative(9.46f, 9.46f, 0f, false, false, 11f, 0f)
                verticalLineTo(46f)
                close()
                moveTo(24f, 4f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, 9f)
                verticalLineToRelative(5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 5.93f, 5.31f)
                arcTo(9.5f, 9.5f, 0f, false, false, 36.5f, 23f)
                horizontalLineToRelative(-0.21f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.54f, -2.5f)
                horizontalLineToRelative(-17.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(13.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(29f)
                verticalLineTo(44f)
                horizontalLineTo(15.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 9f, 37.75f)
                verticalLineToRelative(-13.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 6f, -6.24f)
                verticalLineTo(13f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
                close()
                moveToRelative(12.5f, 21f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveTo(24f, 28.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(0f, -22f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.5f, 6.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 24f, 6.5f)
                close()
            }
        }.build()
        return _LockClosedRibbon48!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedRibbon48: ImageVector? = null
