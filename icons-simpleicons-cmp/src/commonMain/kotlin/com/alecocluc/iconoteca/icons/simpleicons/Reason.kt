package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Reason: ImageVector
    get() {
        if (_Reason != null) {
            return _Reason!!
        }
        _Reason = ImageVector.Builder(
            name = "Reason",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(11.52f, 21.89f)
                lineToRelative(-1.33f, -2.54f)
                horizontalLineTo(8.4f)
                verticalLineToRelative(2.54f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9.2f)
                horizontalLineToRelative(4.13f)
                curveToRelative(2.44f, 0f, 3.83f, 1.19f, 3.83f, 3.24f)
                curveToRelative(0f, 1.39f, -0.58f, 2.4f, -1.64f, 2.96f)
                lineToRelative(1.92f, 3f)
                horizontalLineToRelative(-2.72f)
                close()
                moveToRelative(11.36f, 0f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(-9.2f)
                horizontalLineToRelative(7.24f)
                verticalLineToRelative(1.92f)
                horizontalLineTo(17.9f)
                verticalLineToRelative(1.72f)
                horizontalLineToRelative(4.38f)
                verticalLineToRelative(1.9f)
                lineToRelative(-4.38f, 0.01f)
                verticalLineToRelative(1.73f)
                horizontalLineToRelative(4.99f)
                verticalLineToRelative(1.92f)
                close()
                moveTo(11.68f, 16f)
                curveToRelative(0f, 0.93f, -0.56f, 1.43f, -1.53f, 1.43f)
                horizontalLineTo(8.4f)
                verticalLineToRelative(-2.82f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.97f, 0f, 1.53f, 0.49f, 1.53f, 1.4f)
                close()
            }
        }.build()
        return _Reason!!
    }

@Suppress("ObjectPropertyName")
private var _Reason: ImageVector? = null
