package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BranchFork20: ImageVector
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
                arcToRelative(3f, 3f, 0f, false, true, -2.5f, 2.96f)
                verticalLineTo(10f)
                horizontalLineTo(12f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.54f)
                arcToRelative(3f, 3f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(0.54f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 11f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(1.04f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 0f)
                verticalLineTo(7.96f)
                arcTo(3f, 3f, 0f, true, true, 9f, 5f)
                close()
            }
        }.build()
        return _BranchFork20!!
    }

@Suppress("ObjectPropertyName")
private var _BranchFork20: ImageVector? = null
