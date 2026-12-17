package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafOne24: ImageVector
    get() {
        if (_LeafOne24 != null) {
            return _LeafOne24!!
        }
        _LeafOne24 = ImageVector.Builder(
            name = "LeafOne24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.24f, 3.27f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineToRelative(-3.7f, 3.71f)
                arcToRelative(7f, 7f, 0f, false, false, 4.19f, 11.91f)
                verticalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.36f)
                arcTo(7f, 7f, 0f, false, false, 16.95f, 7f)
                lineToRelative(-3.71f, -3.72f)
                close()
                moveToRelative(-0.49f, 14.11f)
                verticalLineToRelative(-5.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(5.63f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -3.14f, -9.34f)
                lineToRelative(3.71f, -3.7f)
                curveToRelative(0.1f, -0.1f, 0.26f, -0.1f, 0.36f, 0f)
                lineToRelative(3.7f, 3.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -3.13f, 9.34f)
                close()
            }
        }.build()
        return _LeafOne24!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne24: ImageVector? = null
