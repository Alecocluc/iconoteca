package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafTwo16: ImageVector
    get() {
        if (_LeafTwo16 != null) {
            return _LeafTwo16!!
        }
        _LeafTwo16 = ImageVector.Builder(
            name = "LeafTwo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.17f)
                verticalLineToRelative(3f)
                arcToRelative(4.17f, 4.17f, 0f, false, false, 5.33f, 4f)
                curveToRelative(0.16f, 0.42f, 0.39f, 0.8f, 0.66f, 1.14f)
                lineTo(5.2f, 13.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.71f)
                lineToRelative(1.8f, -1.79f)
                arcTo(4.5f, 4.5f, 0f, false, false, 15f, 8.5f)
                verticalLineTo(5.23f)
                curveTo(15f, 4.55f, 14.45f, 4f, 13.77f, 4f)
                horizontalLineTo(10.5f)
                curveToRelative(-0.56f, 0f, -1.1f, 0.1f, -1.6f, 0.3f)
                arcTo(4.17f, 4.17f, 0f, false, false, 5.17f, 2f)
                horizontalLineToRelative(-3f)
                curveTo(1.52f, 2f, 1f, 2.52f, 1f, 3.17f)
                close()
                moveToRelative(7.4f, 8.13f)
                lineToRelative(2.46f, -2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                lineTo(7.7f, 10.58f)
                arcTo(3.5f, 3.5f, 0f, false, true, 10.5f, 5f)
                horizontalLineToRelative(3.27f)
                curveToRelative(0.13f, 0f, 0.23f, 0.1f, 0.23f, 0.23f)
                verticalLineTo(8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.6f, 2.8f)
                close()
                moveTo(5.18f, 3f)
                curveToRelative(1.24f, 0f, 2.32f, 0.72f, 2.84f, 1.76f)
                arcToRelative(4.52f, 4.52f, 0f, false, false, -1.62f, 1.92f)
                lineTo(4.85f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.91f, 1.92f)
                arcToRelative(4.53f, 4.53f, 0f, false, false, 0f, 1.44f)
                arcTo(3.17f, 3.17f, 0f, false, true, 2f, 6.17f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.1f, 0.07f, -0.17f, 0.17f, -0.17f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _LeafTwo16!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo16: ImageVector? = null
