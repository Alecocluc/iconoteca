package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderNone24: ImageVector
    get() {
        if (_BorderNone24 != null) {
            return _BorderNone24!!
        }
        _BorderNone24 = ImageVector.Builder(
            name = "BorderNone24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(-9f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-6f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2f)
                close()
                moveTo(7f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(11f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveTo(7f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(11f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
            }
        }.build()
        return _BorderNone24!!
    }

@Suppress("ObjectPropertyName")
private var _BorderNone24: ImageVector? = null
