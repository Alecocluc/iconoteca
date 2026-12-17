package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderBottom20: ImageVector
    get() {
        if (_BorderBottom20 != null) {
            return _BorderBottom20!!
        }
        _BorderBottom20 = ImageVector.Builder(
            name = "BorderBottom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(5.54f, 4.05f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.59f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.66f)
                arcToRelative(3f, 3f, 0f, false, true, 2.34f, -2.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.6f)
                close()
                moveTo(3.07f, 14.66f)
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
                moveTo(14.6f, 3.06f)
                arcToRelative(3f, 3f, 0f, false, true, 2.36f, 2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.46f)
                arcToRelative(2f, 2f, 0f, false, false, -1.55f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.4f)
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
        return _BorderBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderBottom20: ImageVector? = null
