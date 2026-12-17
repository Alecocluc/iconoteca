package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bookmark20: ImageVector
    get() {
        if (_Bookmark20 != null) {
            return _Bookmark20!!
        }
        _Bookmark20 = ImageVector.Builder(
            name = "Bookmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 4.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(10f, 14.12f)
                lineTo(4.8f, 17.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-13f)
                close()
                moveTo(6.5f, 3f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineToRelative(12.02f)
                lineToRelative(4.7f, -3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0f)
                lineToRelative(4.7f, 3.42f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Bookmark20!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark20: ImageVector? = null
