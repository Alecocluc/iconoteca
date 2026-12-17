package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchFork32: ImageVector
    get() {
        if (_BranchFork32 != null) {
            return _BranchFork32!!
        }
        _BranchFork32 = ImageVector.Builder(
            name = "BranchFork32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 10f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
                moveToRelative(1f, 1.9f)
                arcToRelative(5f, 5f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8.2f)
                arcToRelative(5f, 5f, 0f, true, false, 2f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(9f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineToRelative(-1.1f)
                arcToRelative(5f, 5f, 0f, true, false, -2f, 0f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-4.1f)
                close()
                moveTo(23f, 10f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
                moveTo(12f, 25f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _BranchFork32!!
    }

@Suppress("ObjectPropertyName")
private var _BranchFork32: ImageVector? = null
