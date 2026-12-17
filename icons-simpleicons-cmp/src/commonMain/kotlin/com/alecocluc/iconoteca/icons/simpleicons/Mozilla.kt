package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mozilla: ImageVector
    get() {
        if (_Mozilla != null) {
            return _Mozilla!!
        }
        _Mozilla = ImageVector.Builder(
            name = "Mozilla",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.819f, 24f)
                horizontalLineTo(1.75f)
                verticalLineTo(0f)
                horizontalLineTo(4.82f)
                close()
                moveTo(7.33f, 12.242f)
                horizontalLineTo(19.48f)
                verticalLineToRelative(-0.69f)
                lineTo(11.562f, 8.67f)
                verticalLineTo(6.25f)
                lineToRelative(7.918f, -2.872f)
                verticalLineToRelative(-0.7f)
                horizontalLineTo(10.1f)
                verticalLineTo(0f)
                horizontalLineToRelative(12.149f)
                verticalLineToRelative(4.89f)
                lineToRelative(-6.445f, 2.224f)
                verticalLineToRelative(0.69f)
                lineToRelative(6.445f, 2.224f)
                verticalLineToRelative(4.89f)
                horizontalLineTo(7.33f)
                close()
                moveToRelative(0f, -9.565f)
                horizontalLineToRelative(2.77f)
                verticalLineToRelative(2.77f)
                horizontalLineTo(7.33f)
                close()
            }
        }.build()
        return _Mozilla!!
    }

@Suppress("ObjectPropertyName")
private var _Mozilla: ImageVector? = null
