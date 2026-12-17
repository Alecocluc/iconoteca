package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stimulus: ImageVector
    get() {
        if (_Stimulus != null) {
            return _Stimulus!!
        }
        _Stimulus = ImageVector.Builder(
            name = "Stimulus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.704f, 0f)
                arcTo(0.704f, 0.704f, 0f, false, false, 0f, 0.704f)
                verticalLineToRelative(2.824f)
                horizontalLineToRelative(5.648f)
                arcToRelative(3.064f, 3.064f, 0f, false, true, 1.312f, 0.36f)
                lineToRelative(3.232f, 1.9f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, 0f, 0.712f)
                lineToRelative(-1.536f, 0.904f)
                arcToRelative(1.308f, 1.308f, 0f, false, true, -1.2f, 0f)
                lineToRelative(-1.2f, -0.7f)
                arcToRelative(3.084f, 3.084f, 0f, false, false, -1.316f, -0.36f)
                horizontalLineTo(0f)
                verticalLineToRelative(4.236f)
                horizontalLineToRelative(4.94f)
                arcToRelative(3.028f, 3.028f, 0f, false, false, 1.316f, -0.36f)
                lineToRelative(10.8f, -6.344f)
                arcToRelative(3.008f, 3.008f, 0f, false, true, 1.312f, -0.36f)
                horizontalLineTo(24f)
                verticalLineTo(0.692f)
                arcTo(0.704f, 0.704f, 0f, false, false, 23.296f, 0f)
                close()
                moveTo(19.06f, 6.352f)
                arcToRelative(3.084f, 3.084f, 0f, false, false, -1.316f, 0.36f)
                lineToRelative(-10.8f, 6.348f)
                arcToRelative(3.064f, 3.064f, 0f, false, true, -1.312f, 0.36f)
                horizontalLineTo(0f)
                verticalLineToRelative(4.236f)
                horizontalLineToRelative(4.94f)
                arcToRelative(3.084f, 3.084f, 0f, false, false, 1.316f, -0.36f)
                lineToRelative(10.8f, -6.348f)
                arcToRelative(3.064f, 3.064f, 0f, false, true, 1.312f, -0.36f)
                horizontalLineTo(24f)
                verticalLineTo(6.352f)
                horizontalLineToRelative(-3.376f)
                close()
                moveToRelative(0f, 7.072f)
                arcToRelative(3.084f, 3.084f, 0f, false, false, -1.316f, 0.36f)
                lineToRelative(-10.8f, 6.344f)
                arcToRelative(3.008f, 3.008f, 0f, false, true, -1.312f, 0.36f)
                horizontalLineTo(0f)
                verticalLineToRelative(2.824f)
                arcTo(0.708f, 0.708f, 0f, false, false, 0.704f, 24f)
                horizontalLineToRelative(22.592f)
                arcToRelative(0.708f, 0.708f, 0f, false, false, 0.704f, -0.7f)
                verticalLineToRelative(-2.824f)
                horizontalLineToRelative(-5.648f)
                arcToRelative(3.008f, 3.008f, 0f, false, true, -1.312f, -0.36f)
                lineToRelative(-3.232f, -1.896f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, 0f, -0.716f)
                lineToRelative(1.536f, -0.9f)
                arcToRelative(1.308f, 1.308f, 0f, false, true, 1.2f, 0f)
                lineToRelative(1.2f, 0.696f)
                arcToRelative(3.028f, 3.028f, 0f, false, false, 1.316f, 0.36f)
                horizontalLineTo(24f)
                verticalLineToRelative(-4.236f)
                horizontalLineToRelative(-3.376f)
                close()
            }
        }.build()
        return _Stimulus!!
    }

@Suppress("ObjectPropertyName")
private var _Stimulus: ImageVector? = null
