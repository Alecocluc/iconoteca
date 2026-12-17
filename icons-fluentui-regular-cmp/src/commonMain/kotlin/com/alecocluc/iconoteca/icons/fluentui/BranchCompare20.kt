package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchCompare20: ImageVector
    get() {
        if (_BranchCompare20 != null) {
            return _BranchCompare20!!
        }
        _BranchCompare20 = ImageVector.Builder(
            name = "BranchCompare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.15f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 5f)
                horizontalLineToRelative(1.79f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 7.5f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, true, false, 1f, 0.17f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                close()
                moveTo(17f, 15f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(8f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(9.29f, 16f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 12.5f)
                verticalLineTo(7.83f)
                arcTo(3f, 3f, 0f, true, true, 8f, 5f)
                close()
                moveTo(7f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _BranchCompare20!!
    }

@Suppress("ObjectPropertyName")
private var _BranchCompare20: ImageVector? = null
