package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchFork16: ImageVector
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
                moveTo(5f, 5.95f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 6.5f)
                verticalLineToRelative(-0.55f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(0.55f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineTo(5.95f)
                close()
                moveTo(4.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(6f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _BranchFork16!!
    }

@Suppress("ObjectPropertyName")
private var _BranchFork16: ImageVector? = null
