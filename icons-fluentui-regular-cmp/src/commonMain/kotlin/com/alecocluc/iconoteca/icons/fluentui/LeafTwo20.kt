package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafTwo20: ImageVector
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
                moveTo(2f, 4.32f)
                verticalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, false, 5.58f, 4.97f)
                curveToRelative(0.2f, 0.37f, 0.42f, 0.73f, 0.7f, 1.05f)
                lineToRelative(-2.14f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.14f, -2.13f)
                arcTo(5.5f, 5.5f, 0f, false, false, 18f, 10.5f)
                verticalLineTo(6.4f)
                curveToRelative(0f, -0.77f, -0.63f, -1.4f, -1.4f, -1.4f)
                horizontalLineToRelative(-4.1f)
                curveToRelative(-0.47f, 0f, -0.94f, 0.06f, -1.38f, 0.17f)
                arcTo(5f, 5f, 0f, false, false, 7f, 3f)
                horizontalLineTo(3.32f)
                curveTo(2.59f, 3f, 2f, 3.59f, 2f, 4.32f)
                close()
                moveToRelative(7.7f, 9.7f)
                lineToRelative(3.15f, -3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8.98f, 13.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 6f)
                lineToRelative(4.1f, -0.01f)
                curveToRelative(0.22f, 0f, 0.4f, 0.18f, 0.4f, 0.4f)
                verticalLineToRelative(4.1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -7.3f, 3.52f)
                close()
                moveTo(7f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, 3.15f, 1.53f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, -2.51f, 2.4f)
                lineTo(5.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.08f, 2.08f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.2f, 12f)
                arcTo(4f, 4f, 0f, false, true, 3f, 8f)
                verticalLineTo(4.32f)
                curveToRelative(0f, -0.18f, 0.14f, -0.32f, 0.32f, -0.32f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _LeafTwo20!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo20: ImageVector? = null
