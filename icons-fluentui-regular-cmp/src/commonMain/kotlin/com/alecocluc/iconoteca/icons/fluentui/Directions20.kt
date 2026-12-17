package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Directions20: ImageVector
    get() {
        if (_Directions20 != null) {
            return _Directions20!!
        }
        _Directions20 = ImageVector.Builder(
            name = "Directions20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.88f, 1.88f)
                arcToRelative(3f, 3f, 0f, false, true, 4.24f, 0f)
                lineToRelative(6f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 4.24f)
                lineToRelative(-6f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, -4.24f, 0f)
                lineToRelative(-6f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -4.24f)
                lineToRelative(6f, -6f)
                close()
                moveToRelative(3.53f, 0.7f)
                arcToRelative(2f, 2f, 0f, false, false, -2.83f, 0f)
                lineToRelative(-6f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(6f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(6f, -6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.83f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(-0.76f, 2.57f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.79f, 8f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Directions20!!
    }

@Suppress("ObjectPropertyName")
private var _Directions20: ImageVector? = null
