package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Highway24: ImageVector
    get() {
        if (_Highway24 != null) {
            return _Highway24!!
        }
        _Highway24 = ImageVector.Builder(
            name = "Highway24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.49f, 2.87f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.48f, -0.24f)
                lineToRelative(-3f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.24f)
                lineToRelative(3f, -18.5f)
                close()
                moveToRelative(10.5f, -0.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.48f, 0.24f)
                lineToRelative(3f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, -0.24f)
                lineToRelative(-3f, -18.5f)
                close()
                moveToRelative(-5.24f, 0.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(-1.5f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Highway24!!
    }

@Suppress("ObjectPropertyName")
private var _Highway24: ImageVector? = null
