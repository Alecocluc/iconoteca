package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Highway20: ImageVector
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
                moveTo(6f, 2.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, -0.2f)
                lineToRelative(-2f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0.2f)
                lineToRelative(2f, -14.5f)
                close()
                moveToRelative(9.5f, -0.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.2f)
                lineToRelative(2f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.2f)
                lineToRelative(-2f, -14.5f)
                close()
                moveToRelative(-4.75f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(-1.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(0f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _Highway20!!
    }

@Suppress("ObjectPropertyName")
private var _Highway20: ImageVector? = null
