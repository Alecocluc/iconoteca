package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderTopBottom20: ImageVector
    get() {
        if (_BorderTopBottom20 != null) {
            return _BorderTopBottom20!!
        }
        _BorderTopBottom20 = ImageVector.Builder(
            name = "BorderTopBottom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.07f, 5.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.46f)
                arcTo(2f, 2f, 0f, false, true, 6f, 4f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 1.95f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, -0.66f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.93f, 2.34f)
                close()
                moveToRelative(0f, 9.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, -0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.46f)
                arcTo(2f, 2f, 0f, false, false, 6f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.95f, -1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, 0.66f)
                arcTo(3f, 3f, 0f, false, true, 14f, 17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.93f, -2.34f)
                close()
                moveTo(16.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(3f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _BorderTopBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTopBottom20: ImageVector? = null
