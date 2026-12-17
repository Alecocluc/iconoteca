package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mail32: ImageVector
    get() {
        if (_Mail32 != null) {
            return _Mail32!!
        }
        _Mail32 = ImageVector.Builder(
            name = "Mail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(28f, 10.4f)
                lineToRelative(-12f, 6.46f)
                lineTo(4f, 10.4f)
                verticalLineToRelative(-0.9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 7f)
                horizontalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 9.5f)
                verticalLineToRelative(0.9f)
                close()
                moveTo(4f, 12.67f)
                lineToRelative(11.53f, 6.21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineTo(28f, 12.68f)
                verticalLineToRelative(9.82f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 22.5f)
                verticalLineToRelative(-9.83f)
                close()
            }
        }.build()
        return _Mail32!!
    }

@Suppress("ObjectPropertyName")
private var _Mail32: ImageVector? = null
