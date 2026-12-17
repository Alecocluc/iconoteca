package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafThree16: ImageVector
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
                arcToRelative(4f, 4f, 0f, false, false, -3.48f, 2.03f)
                arcToRelative(5f, 5f, 0f, false, true, 3.6f, 2.14f)
                curveToRelative(0.44f, -0.11f, 0.9f, -0.17f, 1.38f, -0.17f)
                horizontalLineTo(13f)
                verticalLineTo(2.15f)
                curveTo(13f, 1.5f, 12.49f, 1f, 11.85f, 1f)
                horizontalLineTo(9f)
                close()
                moveToRelative(4.76f, 5f)
                curveToRelative(0.68f, 0f, 1.24f, 0.56f, 1.24f, 1.24f)
                verticalLineToRelative(3.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -7.3f, 3.52f)
                lineToRelative(-0.85f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.83f, -0.84f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 2.64f, -7.22f)
                curveToRelative(0.28f, -0.06f, 0.58f, -0.09f, 0.88f, -0.09f)
                horizontalLineToRelative(3.26f)
                close()
                moveTo(7.7f, 12.6f)
                curveToRelative(0.2f, 0.26f, 0.44f, 0.5f, 0.7f, 0.7f)
                lineToRelative(2.45f, -2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7.7f, 12.6f)
                close()
                moveToRelative(0.45f, -7.07f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, -2.51f, 2.4f)
                lineToRelative(-0.79f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.08f, 1.08f)
                arcTo(5.5f, 5.5f, 0f, false, false, 5.2f, 12f)
                arcTo(4f, 4f, 0f, false, true, 1f, 8f)
                verticalLineTo(5.15f)
                curveTo(1f, 4.5f, 1.51f, 4f, 2.15f, 4f)
                horizontalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, true, 3.15f, 1.53f)
                close()
            }
        }.build()
        return _LeafThree16!!
    }

@Suppress("ObjectPropertyName")
private var _LeafThree16: ImageVector? = null
