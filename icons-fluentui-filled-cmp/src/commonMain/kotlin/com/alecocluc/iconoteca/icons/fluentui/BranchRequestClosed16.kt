package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BranchRequestClosed16: ImageVector
    get() {
        if (_BranchRequestClosed16 != null) {
            return _BranchRequestClosed16!!
        }
        _BranchRequestClosed16 = ImageVector.Builder(
            name = "BranchRequestClosed16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4.1f)
                arcTo(2.5f, 2.5f, 0f, true, true, 6f, 3.5f)
                close()
                moveTo(12.5f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.5f, -4.95f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.5f, 4.95f)
                close()
                moveTo(10.65f, 1.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(13.21f, 3.5f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(12.5f, 4.21f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _BranchRequestClosed16!!
    }

@Suppress("ObjectPropertyName")
private var _BranchRequestClosed16: ImageVector? = null
