package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafTwo24: ImageVector
    get() {
        if (_LeafTwo24 != null) {
            return _LeafTwo24!!
        }
        _LeafTwo24 = ImageVector.Builder(
            name = "LeafTwo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.7f)
                verticalLineTo(9f)
                arcToRelative(6f, 6f, 0f, false, false, 6.3f, 6f)
                curveToRelative(0.26f, 0.88f, 0.69f, 1.69f, 1.25f, 2.39f)
                lineToRelative(-2.33f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2.33f, -2.33f)
                arcTo(7f, 7f, 0f, false, false, 22f, 13f)
                verticalLineTo(7.75f)
                curveTo(22f, 6.78f, 21.22f, 6f, 20.25f, 6f)
                horizontalLineTo(15f)
                curveToRelative(-0.58f, 0f, -1.15f, 0.07f, -1.69f, 0.2f)
                arcTo(6f, 6f, 0f, false, false, 8.01f, 3f)
                horizontalLineTo(3.7f)
                curveTo(2.77f, 3f, 2f, 3.76f, 2f, 4.7f)
                close()
                moveToRelative(9.68f, 12.68f)
                lineToRelative(4.1f, -4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4.1f, 4.1f)
                arcTo(5.5f, 5.5f, 0f, false, true, 15f, 7.5f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.14f, 0f, 0.25f, 0.1f, 0.25f, 0.25f)
                verticalLineTo(13f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -8.82f, 4.38f)
                close()
                moveTo(8f, 4.5f)
                curveToRelative(1.66f, 0f, 3.1f, 0.9f, 3.89f, 2.23f)
                arcToRelative(7.03f, 7.03f, 0f, false, false, -2.71f, 2.39f)
                lineToRelative(-1.9f, -1.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.24f, 2.24f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, -0.44f, 2.98f)
                horizontalLineTo(8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3.5f, 9f)
                verticalLineTo(4.7f)
                curveToRelative(0f, -0.1f, 0.1f, -0.2f, 0.2f, -0.2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _LeafTwo24!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo24: ImageVector? = null
