package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Live20: ImageVector
    get() {
        if (_Live20 != null) {
            return _Live20!!
        }
        _Live20 = ImageVector.Builder(
            name = "Live20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.34f, 4.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 9.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.3f)
                close()
                moveToRelative(10.61f, 0f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.71f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -9.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(6.3f, 6.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, 6.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 0f, -7.42f)
                close()
                moveToRelative(6.71f, 0f)
                curveToRelative(0.2f, -0.2f, 0.52f, -0.2f, 0.71f, 0f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 0f, 7.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, -6.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(-3f, 2.46f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Live20!!
    }

@Suppress("ObjectPropertyName")
private var _Live20: ImageVector? = null
