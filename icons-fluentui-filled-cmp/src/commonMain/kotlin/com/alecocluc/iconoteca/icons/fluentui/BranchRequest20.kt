package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BranchRequest20: ImageVector
    get() {
        if (_BranchRequest20 != null) {
            return _BranchRequest20!!
        }
        _BranchRequest20 = ImageVector.Builder(
            name = "BranchRequest20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, -2.5f, 2.96f)
                verticalLineToRelative(4.08f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 0f)
                verticalLineTo(7.96f)
                arcTo(3f, 3f, 0f, true, true, 8f, 5f)
                close()
                moveToRelative(3.85f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(10.71f, 4f)
                horizontalLineToRelative(1.79f)
                arcTo(3.5f, 3.5f, 0f, false, true, 16f, 7.5f)
                verticalLineToRelative(4.67f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, -0.17f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 5f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(1.15f, 1.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
            }
        }.build()
        return _BranchRequest20!!
    }

@Suppress("ObjectPropertyName")
private var _BranchRequest20: ImageVector? = null
