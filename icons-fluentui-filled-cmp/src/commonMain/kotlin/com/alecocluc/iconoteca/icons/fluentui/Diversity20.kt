package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Diversity20: ImageVector
    get() {
        if (_Diversity20 != null) {
            return _Diversity20!!
        }
        _Diversity20 = ImageVector.Builder(
            name = "Diversity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.47f, 3.45f)
                arcToRelative(1.71f, 1.71f, 0f, false, true, 3.06f, 0f)
                lineToRelative(1.78f, 3.54f)
                arcTo(1.73f, 1.73f, 0f, false, true, 7.78f, 9.5f)
                horizontalLineTo(4.22f)
                arcTo(1.73f, 1.73f, 0f, false, true, 2.7f, 6.99f)
                lineToRelative(1.78f, -3.54f)
                close()
                moveTo(11f, 4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 7.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(2.5f, 6.33f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0f)
                lineToRelative(1.98f, 1.15f)
                curveToRelative(0.31f, 0.18f, 0.5f, 0.5f, 0.5f, 0.87f)
                verticalLineToRelative(2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.5f, 0.86f)
                lineToRelative(-1.98f, 1.15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0f)
                lineToRelative(-2f, -1.15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.5f, -0.87f)
                verticalLineToRelative(-2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.5f, -0.86f)
                lineToRelative(2f, -1.15f)
                close()
                moveTo(3f, 14f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
        }.build()
        return _Diversity20!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity20: ImageVector? = null
