package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fox: ImageVector
    get() {
        if (_Fox != null) {
            return _Fox!!
        }
        _Fox = ImageVector.Builder(
            name = "Fox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.069f, 9.7f)
                horizontalLineToRelative(3.42f)
                lineTo(6.3f, 6.932f)
                horizontalLineTo(0f)
                verticalLineToRelative(10.136f)
                horizontalLineToRelative(3.069f)
                verticalLineTo(13.8f)
                horizontalLineToRelative(2.789f)
                verticalLineToRelative(-2.778f)
                horizontalLineTo(3.069f)
                close()
                moveTo(24f, 6.932f)
                horizontalLineToRelative(-3.291f)
                lineTo(19.48f, 9.1f)
                lineToRelative(-1.231f, -2.168f)
                horizontalLineToRelative(-3.292f)
                lineToRelative(2.871f, 5.076f)
                lineToRelative(-2.871f, 5.06f)
                horizontalLineToRelative(3.308f)
                lineToRelative(1.215f, -2.142f)
                lineToRelative(1.213f, 2.142f)
                horizontalLineTo(24f)
                lineToRelative(-2.871f, -5.06f)
                close()
                moveToRelative(-12.592f, 0f)
                arcTo(5.067f, 5.067f, 0f, true, false, 16.475f, 12f)
                arcToRelative(5.067f, 5.067f, 0f, false, false, -5.067f, -5.065f)
                close()
                moveToRelative(0.888f, 7.146f)
                arcToRelative(0.867f, 0.867f, 0f, false, true, -0.873f, 0.847f)
                arcToRelative(0.847f, 0.847f, 0f, false, true, -0.837f, -0.858f)
                verticalLineTo(9.919f)
                arcToRelative(0.882f, 0.882f, 0f, false, true, 0.837f, -0.9f)
                arcToRelative(0.913f, 0.913f, 0f, false, true, 0.873f, 0.9f)
                close()
            }
        }.build()
        return _Fox!!
    }

@Suppress("ObjectPropertyName")
private var _Fox: ImageVector? = null
