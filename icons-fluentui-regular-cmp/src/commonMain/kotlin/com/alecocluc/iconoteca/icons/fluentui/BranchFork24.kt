package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchFork24: ImageVector
    get() {
        if (_BranchFork24 != null) {
            return _BranchFork24!!
        }
        _BranchFork24 = ImageVector.Builder(
            name = "BranchFork24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3f, 3.46f)
                verticalLineToRelative(2.54f)
                horizontalLineToRelative(6.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-0.4f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 1.5f, 0.11f)
                verticalLineToRelative(0.29f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14.25f, 13f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.04f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.5f, 0.1f)
                verticalLineTo(8.86f)
                arcTo(3.5f, 3.5f, 0f, true, true, 11f, 5.5f)
                close()
                moveToRelative(-3.5f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-8f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _BranchFork24!!
    }

@Suppress("ObjectPropertyName")
private var _BranchFork24: ImageVector? = null
