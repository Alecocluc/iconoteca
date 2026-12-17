package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BranchFork16: ImageVector
    get() {
        if (_BranchFork16 != null) {
            return _BranchFork16!!
        }
        _BranchFork16 = ImageVector.Builder(
            name = "BranchFork16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.55f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(0.55f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 9f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.05f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4.1f)
                arcTo(2.5f, 2.5f, 0f, true, true, 7f, 3.5f)
                close()
            }
        }.build()
        return _BranchFork16!!
    }

@Suppress("ObjectPropertyName")
private var _BranchFork16: ImageVector? = null
