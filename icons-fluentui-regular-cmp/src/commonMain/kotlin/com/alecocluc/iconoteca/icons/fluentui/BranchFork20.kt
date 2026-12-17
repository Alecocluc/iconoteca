package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchFork20: ImageVector
    get() {
        if (_BranchFork20 != null) {
            return _BranchFork20!!
        }
        _BranchFork20 = ImageVector.Builder(
            name = "BranchFork20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, -3.5f, 2.96f)
                verticalLineToRelative(4.08f)
                arcToRelative(3f, 3f, 0f, true, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-0.54f)
                arcToRelative(3f, 3f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(0.54f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(6.5f)
                verticalLineTo(7.96f)
                arcTo(3f, 3f, 0f, false, false, 9f, 5f)
                close()
                moveTo(6f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(0f, 10f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveTo(16f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _BranchFork20!!
    }

@Suppress("ObjectPropertyName")
private var _BranchFork20: ImageVector? = null
