package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagDismiss16: ImageVector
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
                moveTo(6.3f, 1.6f)
                lineTo(1.52f, 6.33f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.31f, 3.28f)
                curveToRelative(0.21f, 0.2f, 0.45f, 0.36f, 0.7f, 0.46f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.43f, -7.31f)
                lineTo(13f, 3f)
                arcTo(2f, 2f, 0f, false, false, 10.97f, 1f)
                lineToRelative(-3.26f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.42f, 0.59f)
                close()
                moveToRelative(4.05f, 3.06f)
                curveToRelative(-0.3f, 0.3f, -0.79f, 0.3f, -1.09f, 0f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0f, -1.08f)
                curveToRelative(0.3f, -0.3f, 0.8f, -0.3f, 1.1f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.78f, 0f, 1.08f)
                close()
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
            }
        }.build()
        return _TagDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _TagDismiss16: ImageVector? = null
