package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafThree16: ImageVector
    get() {
        if (_LeafThree16 != null) {
            return _LeafThree16!!
        }
        _LeafThree16 = ImageVector.Builder(
            name = "LeafThree16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1f)
                horizontalLineToRelative(2.85f)
                curveTo(12.5f, 1f, 13f, 1.51f, 13f, 2.15f)
                verticalLineTo(5f)
                curveToRelative(0f, 0.35f, -0.04f, 0.68f, -0.13f, 1f)
                horizontalLineToRelative(0.89f)
                curveToRelative(0.68f, 0f, 1.24f, 0.56f, 1.24f, 1.24f)
                verticalLineToRelative(3.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -7.3f, 3.52f)
                lineToRelative(-0.85f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.83f, -0.84f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -0.78f, -1.5f)
                arcTo(4f, 4f, 0f, false, true, 1f, 8f)
                verticalLineTo(5.15f)
                curveTo(1f, 4.5f, 1.51f, 4f, 2.15f, 4f)
                horizontalLineToRelative(2.98f)
                arcTo(4f, 4f, 0f, false, true, 9f, 1f)
                close()
                moveToRelative(1.85f, 9.85f)
                lineTo(8.4f, 13.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.6f, -2.8f)
                verticalLineTo(7.24f)
                curveToRelative(0f, -0.13f, -0.1f, -0.24f, -0.24f, -0.24f)
                horizontalLineTo(10.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(2.45f, -2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
                moveTo(11.83f, 6f)
                arcTo(3f, 3f, 0f, false, false, 12f, 5f)
                verticalLineTo(2.15f)
                arcToRelative(0.15f, 0.15f, 0f, false, false, -0.15f, -0.15f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -2.88f, 2.16f)
                arcToRelative(4.01f, 4.01f, 0f, false, true, 2.54f, 2.23f)
                curveTo(9.22f, 6.14f, 9.85f, 6f, 10.5f, 6f)
                horizontalLineToRelative(1.33f)
                close()
                moveToRelative(-4.04f, 0.9f)
                arcTo(3f, 3f, 0f, false, false, 5f, 5f)
                horizontalLineTo(2.15f)
                arcToRelative(0.15f, 0.15f, 0f, false, false, -0.15f, 0.15f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, 4.01f, 2.83f)
                arcToRelative(4.57f, 4.57f, 0f, false, true, 0.05f, -1.06f)
                lineTo(4.15f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.53f, 1.53f)
                curveToRelative(0.32f, -0.7f, 0.8f, -1.32f, 1.41f, -1.78f)
                close()
            }
        }.build()
        return _LeafThree16!!
    }

@Suppress("ObjectPropertyName")
private var _LeafThree16: ImageVector? = null
