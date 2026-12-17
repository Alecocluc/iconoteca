package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackVertical16: ImageVector
    get() {
        if (_StackVertical16 != null) {
            return _StackVertical16!!
        }
        _StackVertical16 = ImageVector.Builder(
            name = "StackVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-7f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.2f)
                curveToRelative(0.3f, -0.12f, 0.64f, -0.2f, 1f, -0.2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.36f, 0f, 0.7f, 0.08f, 1f, 0.2f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.2f)
                curveToRelative(0.3f, -0.12f, 0.64f, -0.2f, 1f, -0.2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.36f, 0f, 0.7f, 0.08f, 1f, 0.2f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _StackVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical16: ImageVector? = null
