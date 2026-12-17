package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Merge16: ImageVector
    get() {
        if (_Merge16 != null) {
            return _Merge16!!
        }
        _Merge16 = ImageVector.Builder(
            name = "Merge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7.5f)
                horizontalLineTo(9.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.9f, -0.87f)
                lineToRelative(-1.5f, -1.76f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.58f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.08f)
                curveToRelative(0.44f, 0f, 0.85f, 0.2f, 1.14f, 0.52f)
                lineToRelative(1.5f, 1.76f)
                curveToRelative(0.25f, 0.29f, 0.54f, 0.53f, 0.86f, 0.72f)
                curveToRelative(-0.32f, 0.2f, -0.61f, 0.43f, -0.86f, 0.72f)
                lineToRelative(-1.5f, 1.76f)
                curveToRelative(-0.29f, 0.33f, -0.7f, 0.52f, -1.14f, 0.52f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.9f, -0.87f)
                lineToRelative(1.5f, -1.76f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.9f, -0.87f)
                horizontalLineToRelative(2.53f)
                lineToRelative(-2.29f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, 0.66f)
                lineToRelative(3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.66f)
                lineToRelative(-3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.76f, 0.66f)
                lineToRelative(2.3f, 2.67f)
                horizontalLineToRelative(-0.92f)
                close()
            }
        }.build()
        return _Merge16!!
    }

@Suppress("ObjectPropertyName")
private var _Merge16: ImageVector? = null
