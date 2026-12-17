package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafTwo24: ImageVector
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
                moveTo(3.7f, 2f)
                curveTo(2.78f, 2f, 2f, 2.76f, 2f, 3.7f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, 5.92f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 1.4f, -4.45f)
                lineTo(6.23f, 7.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.1f, 2.1f)
                arcTo(7.98f, 7.98f, 0f, false, true, 13.7f, 6.1f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                horizontalLineTo(3.7f)
                close()
                moveToRelative(5.85f, 16.39f)
                lineToRelative(-2.33f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.33f, -2.33f)
                arcTo(7f, 7f, 0f, false, false, 22f, 14f)
                verticalLineTo(8.75f)
                curveTo(22f, 7.78f, 21.22f, 7f, 20.25f, 7f)
                horizontalLineTo(15f)
                arcToRelative(7f, 7f, 0f, false, false, -5.45f, 11.39f)
                close()
                moveToRelative(6.23f, -4.1f)
                lineToRelative(-4.1f, 4.09f)
                curveToRelative(-0.4f, -0.3f, -0.75f, -0.66f, -1.06f, -1.06f)
                lineToRelative(4.1f, -4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _LeafTwo24!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo24: ImageVector? = null
