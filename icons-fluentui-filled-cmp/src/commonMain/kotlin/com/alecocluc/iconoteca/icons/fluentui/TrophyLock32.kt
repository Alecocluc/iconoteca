package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TrophyLock32: ImageVector
    get() {
        if (_TrophyLock32 != null) {
            return _TrophyLock32!!
        }
        _TrophyLock32 = ImageVector.Builder(
            name = "TrophyLock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.25f, 16f)
                arcTo(8f, 8f, 0f, false, false, 15f, 21.93f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 27.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7.3f)
                curveToRelative(-0.2f, -0.46f, -0.3f, -0.97f, -0.3f, -1.5f)
                verticalLineToRelative(-6f)
                arcToRelative(4f, 4f, 0f, false, true, 3.08f, -3.9f)
                arcToRelative(5f, 5f, 0f, false, true, 6.87f, -3.7f)
                arcTo(4.49f, 4.49f, 0f, false, false, 28f, 11.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(11f)
                close()
                moveToRelative(13f, 11.95f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                close()
                moveTo(8f, 7f)
                verticalLineToRelative(6.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -2.45f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(13f, 13f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(2f, -0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(3.5f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _TrophyLock32!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyLock32: ImageVector? = null
