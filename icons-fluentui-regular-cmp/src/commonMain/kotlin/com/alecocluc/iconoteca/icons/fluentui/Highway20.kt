package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Highway20: ImageVector
    get() {
        if (_Highway20 != null) {
            return _Highway20!!
        }
        _Highway20 = ImageVector.Builder(
            name = "Highway20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.14f)
                lineToRelative(-2f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.14f)
                lineToRelative(2f, -15f)
                close()
                moveToRelative(9f, -0.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.14f)
                lineToRelative(2f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.14f)
                lineToRelative(-2f, -15f)
                close()
                moveToRelative(-4.5f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-1f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Highway20!!
    }

@Suppress("ObjectPropertyName")
private var _Highway20: ImageVector? = null
