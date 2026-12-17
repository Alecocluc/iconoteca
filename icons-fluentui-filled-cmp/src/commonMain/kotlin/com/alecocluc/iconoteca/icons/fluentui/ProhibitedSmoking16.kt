package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProhibitedSmoking16: ImageVector
    get() {
        if (_ProhibitedSmoking16 != null) {
            return _ProhibitedSmoking16!!
        }
        _ProhibitedSmoking16 = ImageVector.Builder(
            name = "ProhibitedSmoking16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.05f, 3.05f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 9.9f)
                arcToRelative(7f, 7f, 0f, false, true, -9.9f, -9.9f)
                close()
                moveTo(9.06f, 8f)
                horizontalLineToRelative(2.44f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(7.56f)
                lineToRelative(-2.88f, 2.88f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 7.7f, -7.7f)
                lineTo(9.06f, 8f)
                close()
                moveToRelative(2.26f, -4.38f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.7f, 7.7f)
                lineTo(6f, 8.94f)
                verticalLineTo(8f)
                horizontalLineToRelative(0.94f)
                lineToRelative(4.38f, -4.38f)
                close()
                moveTo(5f, 9.5f)
                horizontalLineToRelative(-0.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 9f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, -5.36f)
                curveToRelative(0f, -0.16f, 0.21f, -0.21f, 0.28f, -0.07f)
                lineToRelative(0.41f, 0.81f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.3f, 0.93f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.4f, 0.62f)
                verticalLineToRelative(0.8f)
                curveToRelative(0f, 0.21f, -0.28f, 0.3f, -0.39f, 0.1f)
                lineToRelative(-0.47f, -0.78f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 0.53f, -1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.34f, -0.46f)
                verticalLineToRelative(-0.51f)
                close()
            }
        }.build()
        return _ProhibitedSmoking16!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedSmoking16: ImageVector? = null
