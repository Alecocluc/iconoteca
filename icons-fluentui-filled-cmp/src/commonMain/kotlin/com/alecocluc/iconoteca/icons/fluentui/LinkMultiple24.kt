package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkMultiple24: ImageVector
    get() {
        if (_LinkMultiple24 != null) {
            return _LinkMultiple24!!
        }
        _LinkMultiple24 = ImageVector.Builder(
            name = "LinkMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.99f, 10.63f)
                curveToRelative(0.04f, -0.7f, 0.19f, -1.37f, 0.43f, -2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(6f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(12.61f, 8.21f)
                arcTo(3f, 3f, 0f, false, true, 18f, 18f)
                horizontalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(7f)
                arcToRelative(5f, 5f, 0f, false, false, 1.5f, -9.77f)
                curveToRelative(-0.03f, 0.7f, -0.16f, 1.36f, -0.39f, 1.98f)
                close()
            }
        }.build()
        return _LinkMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkMultiple24: ImageVector? = null
