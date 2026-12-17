package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchRequest16: ImageVector
    get() {
        if (_BranchRequest16 != null) {
            return _BranchRequest16!!
        }
        _BranchRequest16 = ImageVector.Builder(
            name = "BranchRequest16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 10.05f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 3f)
                horizontalLineTo(8.71f)
                lineToRelative(1.14f, -1.15f)
                curveToRelative(0.2f, -0.19f, 0.2f, -0.51f, 0f, -0.7f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.2f, 0.19f, -0.2f, 0.51f, 0f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.19f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                curveToRelative(0.2f, -0.19f, 0.2f, -0.51f, 0f, -0.7f)
                lineTo(8.71f, 4f)
                horizontalLineToRelative(1.79f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.55f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                close()
                moveTo(12.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(6f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -3f, 2.45f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-4.1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 3.5f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(3f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _BranchRequest16!!
    }

@Suppress("ObjectPropertyName")
private var _BranchRequest16: ImageVector? = null
