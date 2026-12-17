package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagClock32: ImageVector
    get() {
        if (_FlagClock32 != null) {
            return _FlagClock32!!
        }
        _FlagClock32 = ImageVector.Builder(
            name = "FlagClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, 1.6f)
                lineTo(23.25f, 12f)
                lineToRelative(1.65f, 2.2f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, -2.63f, -0.17f)
                lineTo(21.2f, 12.6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.2f)
                lineTo(26f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(7.94f)
                curveToRelative(-0.32f, 0.63f, -0.56f, 1.3f, -0.72f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(18f, 26f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _FlagClock32!!
    }

@Suppress("ObjectPropertyName")
private var _FlagClock32: ImageVector? = null
