package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Highway24: ImageVector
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
                moveTo(7.99f, 3.16f)
                arcTo(1f, 1f, 0f, true, false, 6f, 2.84f)
                lineToRelative(-3f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 1.98f, 0.32f)
                lineToRelative(3f, -18f)
                close()
                moveToRelative(10f, -0.32f)
                arcToRelative(1f, 1f, 0f, false, false, -1.98f, 0.32f)
                lineToRelative(3f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 1.98f, -0.32f)
                lineToRelative(-3f, -18f)
                close()
                moveTo(13f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 10.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Highway24!!
    }

@Suppress("ObjectPropertyName")
private var _Highway24: ImageVector? = null
