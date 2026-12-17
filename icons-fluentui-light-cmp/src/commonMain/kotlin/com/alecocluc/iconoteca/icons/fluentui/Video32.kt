package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Video32: ImageVector
    get() {
        if (_Video32 != null) {
            return _Video32!!
        }
        _Video32 = ImageVector.Builder(
            name = "Video32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 10f)
                verticalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 23f, 22f)
                verticalLineToRelative(-1.48f)
                lineToRelative(4.02f, 3.1f)
                curveToRelative(1.22f, 0.93f, 2.98f, 0.06f, 2.98f, -1.47f)
                verticalLineTo(9.85f)
                curveToRelative(0f, -1.53f, -1.76f, -2.4f, -2.98f, -1.46f)
                lineTo(23f, 11.49f)
                verticalLineTo(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-12f)
                close()
                moveToRelative(15.5f, 7f)
                verticalLineTo(22f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-12f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 22f)
                verticalLineTo(10f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(12f)
                arcTo(3.5f, 3.5f, 0f, false, true, 22f, 10f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(1f, 6.75f)
                verticalLineToRelative(-6.5f)
                lineToRelative(4.63f, -3.57f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, 1.37f, 0.67f)
                verticalLineToRelative(12.3f)
                curveToRelative(0f, 0.7f, -0.81f, 1.1f, -1.37f, 0.67f)
                lineTo(23f, 19.25f)
                close()
            }
        }.build()
        return _Video32!!
    }

@Suppress("ObjectPropertyName")
private var _Video32: ImageVector? = null
