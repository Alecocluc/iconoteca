package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PauseOff16: ImageVector
    get() {
        if (_PauseOff16 != null) {
            return _PauseOff16!!
        }
        _PauseOff16 = ImageVector.Builder(
            name = "PauseOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.15f, 13.85f)
                lineToRelative(1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(-0.1f, 0.2f, -0.15f, 0.42f, -0.15f, 0.65f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7.7f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(2.8f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.65f, -0.15f)
                close()
                moveTo(9f, 6.88f)
                lineToRelative(5f, 5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveTo(9.67f, 2f, 9f, 2.67f, 9f, 3.5f)
                verticalLineToRelative(3.38f)
                close()
                moveTo(4.12f, 2f)
                lineTo(7f, 4.88f)
                verticalLineTo(3.5f)
                curveTo(7f, 2.67f, 6.33f, 2f, 5.5f, 2f)
                horizontalLineTo(4.12f)
                close()
            }
        }.build()
        return _PauseOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PauseOff16: ImageVector? = null
