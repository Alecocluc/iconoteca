package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BranchRequestClosed20: ImageVector
    get() {
        if (_BranchRequestClosed20 != null) {
            return _BranchRequestClosed20!!
        }
        _BranchRequestClosed20 = ImageVector.Builder(
            name = "BranchRequestClosed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7.96f)
                arcToRelative(3f, 3f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(4.08f)
                arcToRelative(3f, 3f, 0f, true, false, 1f, 0f)
                verticalLineTo(7.96f)
                close()
                moveTo(18f, 15f)
                arcToRelative(3f, 3f, 0f, true, true, -3.5f, -2.96f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.54f)
                arcTo(3f, 3f, 0f, false, true, 18f, 15f)
                close()
                moveTo(13.35f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(14.29f, 5f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(15f, 5.71f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(15.71f, 5f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(15f, 4.29f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _BranchRequestClosed20!!
    }

@Suppress("ObjectPropertyName")
private var _BranchRequestClosed20: ImageVector? = null
