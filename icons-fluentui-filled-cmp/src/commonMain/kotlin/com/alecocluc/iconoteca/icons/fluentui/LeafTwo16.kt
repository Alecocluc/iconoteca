package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafTwo16: ImageVector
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
                moveTo(2.17f, 2f)
                curveTo(1.52f, 2f, 1f, 2.52f, 1f, 3.17f)
                verticalLineToRelative(3f)
                arcToRelative(4.17f, 4.17f, 0f, false, false, 4.31f, 4.17f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.08f, -3.4f)
                lineTo(4.15f, 5.84f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.79f, 0.78f)
                arcToRelative(5.52f, 5.52f, 0f, false, true, 2.69f, -2.48f)
                arcTo(4.16f, 4.16f, 0f, false, false, 5.17f, 2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(4.81f, 9.3f)
                lineTo(5.2f, 13.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.8f, -1.78f)
                arcTo(4.5f, 4.5f, 0f, false, false, 15f, 8.5f)
                verticalLineTo(5.23f)
                curveTo(15f, 4.55f, 14.45f, 4f, 13.77f, 4f)
                horizontalLineTo(10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.52f, 7.3f)
                close()
                moveToRelative(3.88f, -2.45f)
                lineTo(8.4f, 11.3f)
                curveToRelative(-0.26f, -0.2f, -0.5f, -0.44f, -0.7f, -0.7f)
                lineToRelative(2.45f, -2.46f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _LeafTwo16!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo16: ImageVector? = null
