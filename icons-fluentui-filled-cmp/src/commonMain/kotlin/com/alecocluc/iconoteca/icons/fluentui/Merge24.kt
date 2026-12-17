package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Merge24: ImageVector
    get() {
        if (_Merge24 != null) {
            return _Merge24!!
        }
        _Merge24 = ImageVector.Builder(
            name = "Merge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.76f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineToRelative(2.95f, 2.95f)
                arcToRelative(3f, 3f, 0f, false, false, 2.12f, 0.88f)
                horizontalLineToRelative(3.92f)
                lineTo(15.3f, 7.71f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.41f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineToRelative(3.3f, -3.3f)
                horizontalLineToRelative(-3.97f)
                arcToRelative(3f, 3f, 0f, false, false, -2.08f, 0.88f)
                lineToRelative(-2.95f, 2.95f)
                arcTo(4f, 4f, 0f, false, true, 6.76f, 18f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.76f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, -0.59f)
                lineToRelative(2.95f, -2.95f)
                arcToRelative(5f, 5f, 0f, false, true, 0.54f, -0.46f)
                arcToRelative(5f, 5f, 0f, false, true, -0.54f, -0.46f)
                lineTo(8.17f, 8.59f)
                arcTo(2f, 2f, 0f, false, false, 6.76f, 8f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _Merge24!!
    }

@Suppress("ObjectPropertyName")
private var _Merge24: ImageVector? = null
