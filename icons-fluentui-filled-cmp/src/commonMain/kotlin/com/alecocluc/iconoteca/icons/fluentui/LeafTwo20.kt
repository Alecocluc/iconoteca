package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafTwo20: ImageVector
    get() {
        if (_LeafTwo20 != null) {
            return _LeafTwo20!!
        }
        _LeafTwo20 = ImageVector.Builder(
            name = "LeafTwo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.32f, 3f)
                curveTo(2.59f, 3f, 2f, 3.59f, 2f, 4.32f)
                verticalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, false, 4.49f, 4.97f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.05f, -4.82f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.71f, -0.7f)
                lineTo(6.9f, 7.19f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 3.51f, -2.85f)
                arcTo(4.98f, 4.98f, 0f, false, false, 7f, 3f)
                horizontalLineTo(3.32f)
                close()
                moveToRelative(4.95f, 11.02f)
                lineToRelative(-2.13f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2.14f, -2.13f)
                arcTo(5.5f, 5.5f, 0f, false, false, 18f, 10.5f)
                verticalLineTo(6.4f)
                curveToRelative(0f, -0.77f, -0.63f, -1.4f, -1.4f, -1.4f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.23f, 9.02f)
                close()
                moveToRelative(4.58f, -3.17f)
                lineTo(9.7f, 14.02f)
                curveToRelative(-0.26f, -0.21f, -0.5f, -0.45f, -0.7f, -0.71f)
                lineToRelative(3.16f, -3.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _LeafTwo20!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo20: ImageVector? = null
