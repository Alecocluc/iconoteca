package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagClock28: ImageVector
    get() {
        if (_FlagClock28 != null) {
            return _FlagClock28!!
        }
        _FlagClock28 = ImageVector.Builder(
            name = "FlagClock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 16.5f)
                verticalLineToRelative(-12f)
                horizontalLineToRelative(16.4f)
                lineToRelative(-3.53f, 5.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.8f)
                lineToRelative(1.34f, 2.14f)
                arcToRelative(7.57f, 7.57f, 0f, false, true, 1.8f, 0.03f)
                lineToRelative(-1.62f, -2.57f)
                lineToRelative(4f, -6.35f)
                arcTo(0.75f, 0.75f, 0f, false, false, 23.24f, 3f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(7.93f)
                curveToRelative(0.18f, -0.53f, 0.43f, -1.03f, 0.72f, -1.5f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(21.5f, 4f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _FlagClock28!!
    }

@Suppress("ObjectPropertyName")
private var _FlagClock28: ImageVector? = null
