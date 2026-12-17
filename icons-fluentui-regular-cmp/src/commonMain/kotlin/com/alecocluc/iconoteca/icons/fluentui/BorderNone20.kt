package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderNone20: ImageVector
    get() {
        if (_BorderNone20 != null) {
            return _BorderNone20!!
        }
        _BorderNone20 = ImageVector.Builder(
            name = "BorderNone20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-2.46f, 0.55f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.59f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.66f)
                arcToRelative(3f, 3f, 0f, false, true, 2.34f, -2.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.6f)
                close()
                moveToRelative(0f, 11.9f)
                arcToRelative(2f, 2f, 0f, false, true, -1.5f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.59f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.66f)
                arcToRelative(3f, 3f, 0f, false, false, 2.34f, 2.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.6f)
                close()
                moveToRelative(9.05f, -12.9f)
                arcToRelative(3f, 3f, 0f, false, true, 2.36f, 2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.47f)
                arcToRelative(2f, 2f, 0f, false, false, -1.55f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.4f)
                close()
                moveToRelative(-0.13f, 12.9f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.59f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, 0.66f)
                arcToRelative(3f, 3f, 0f, false, true, -2.34f, 2.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.6f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveToRelative(5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _BorderNone20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderNone20: ImageVector? = null
