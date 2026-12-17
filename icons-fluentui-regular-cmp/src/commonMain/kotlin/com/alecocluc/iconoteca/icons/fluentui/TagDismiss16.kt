package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagDismiss16: ImageVector
    get() {
        if (_TagDismiss16 != null) {
            return _TagDismiss16!!
        }
        _TagDismiss16 = ImageVector.Builder(
            name = "TagDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(1.85f, -6.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.14f, 1.15f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.15f, -1.14f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(-2f, -3.99f)
                curveToRelative(-0.3f, 0.3f, -0.78f, 0.3f, -1.08f, 0f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0f, -1.08f)
                curveToRelative(0.3f, -0.3f, 0.78f, -0.3f, 1.09f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.78f, 0f, 1.08f)
                close()
                moveToRelative(-8.82f, 4.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(6.3f, 1.6f)
                curveToRelative(0.38f, -0.37f, 0.89f, -0.58f, 1.42f, -0.59f)
                lineTo(10.97f, 1f)
                arcTo(2f, 2f, 0f, false, true, 13f, 3.02f)
                lineToRelative(-0.02f, 2.57f)
                curveToRelative(-0.32f, -0.16f, -0.66f, -0.3f, -1f, -0.4f)
                verticalLineTo(3.02f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1.01f)
                lineToRelative(-3.27f, 0.01f)
                curveToRelative(-0.26f, 0f, -0.52f, 0.11f, -0.7f, 0.3f)
                lineTo(2.25f, 7.04f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.8f, 2.79f)
                curveToRelative(0.08f, 0.59f, 0.25f, 1.15f, 0.5f, 1.66f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, -0.45f)
                lineToRelative(-3.32f, -3.3f)
                close()
            }
        }.build()
        return _TagDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _TagDismiss16: ImageVector? = null
