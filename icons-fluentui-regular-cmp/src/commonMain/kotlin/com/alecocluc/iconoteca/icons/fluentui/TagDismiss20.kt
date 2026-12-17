package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagDismiss20: ImageVector
    get() {
        if (_TagDismiss20 != null) {
            return _TagDismiss20!!
        }
        _TagDismiss20 = ImageVector.Builder(
            name = "TagDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-2.87f, -5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 0.58f)
                lineTo(3.02f, 9.25f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(2f, 2f, 0f, false, false, 1.95f, 0.51f)
                curveToRelative(-0.2f, -0.29f, -0.36f, -0.6f, -0.5f, -0.93f)
                arcToRelative(1f, 1f, 0f, false, true, -0.74f, -0.29f)
                lineToRelative(-4.95f, -4.95f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineToRelative(6.68f, -6.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0.71f, -0.29f)
                lineToRelative(4.9f, 0.03f)
                arcToRelative(1f, 1f, 0f, false, true, 0.99f, 1f)
                verticalLineToRelative(4.95f)
                arcToRelative(1f, 1f, 0f, false, true, -0.16f, 0.55f)
                curveToRelative(0.3f, 0.14f, 0.6f, 0.31f, 0.86f, 0.5f)
                arcToRelative(2f, 2f, 0f, false, false, 0.3f, -1.05f)
                verticalLineTo(4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, -2f)
                lineTo(11.12f, 2f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _TagDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _TagDismiss20: ImageVector? = null
