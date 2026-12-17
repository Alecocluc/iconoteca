package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Markdown: ImageVector
    get() {
        if (_Markdown != null) {
            return _Markdown!!
        }
        _Markdown = ImageVector.Builder(
            name = "Markdown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.27f, 19.385f)
                horizontalLineTo(1.73f)
                arcTo(1.73f, 1.73f, 0f, false, true, 0f, 17.655f)
                verticalLineTo(6.345f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 1.73f, -1.73f)
                horizontalLineToRelative(20.54f)
                arcTo(1.73f, 1.73f, 0f, false, true, 24f, 6.345f)
                verticalLineToRelative(11.308f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -1.73f, 1.731f)
                close()
                moveTo(5.769f, 15.923f)
                verticalLineToRelative(-4.5f)
                lineToRelative(2.308f, 2.885f)
                lineToRelative(2.307f, -2.885f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(2.308f)
                verticalLineTo(8.078f)
                horizontalLineToRelative(-2.308f)
                lineToRelative(-2.307f, 2.885f)
                lineToRelative(-2.308f, -2.885f)
                horizontalLineTo(3.46f)
                verticalLineToRelative(7.847f)
                close()
                moveTo(21.232f, 12f)
                horizontalLineToRelative(-2.309f)
                verticalLineTo(8.077f)
                horizontalLineToRelative(-2.307f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2.308f)
                lineToRelative(3.461f, 4.039f)
                close()
            }
        }.build()
        return _Markdown!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown: ImageVector? = null
