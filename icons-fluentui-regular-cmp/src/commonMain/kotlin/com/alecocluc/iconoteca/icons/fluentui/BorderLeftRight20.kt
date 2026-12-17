package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderLeftRight20: ImageVector
    get() {
        if (_BorderLeftRight20 != null) {
            return _BorderLeftRight20!!
        }
        _BorderLeftRight20 = ImageVector.Builder(
            name = "BorderLeftRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.66f, 3.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, 0.6f)
                arcTo(2f, 2f, 0f, false, true, 16f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.6f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.38f)
                arcTo(3f, 3f, 0f, false, false, 17f, 14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.34f, -2.93f)
                close()
                moveToRelative(-9.32f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.6f)
                arcTo(2f, 2f, 0f, false, false, 4f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.6f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.38f)
                arcTo(3f, 3f, 0f, false, true, 3f, 14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.34f, -2.93f)
                close()
                moveTo(8f, 16.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _BorderLeftRight20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderLeftRight20: ImageVector? = null
