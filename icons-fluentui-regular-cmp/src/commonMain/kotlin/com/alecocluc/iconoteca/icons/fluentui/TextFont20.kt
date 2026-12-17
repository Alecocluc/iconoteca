package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFont20: ImageVector
    get() {
        if (_TextFont20 != null) {
            return _TextFont20!!
        }
        _TextFont20 = ImageVector.Builder(
            name = "TextFont20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineTo(8.9f, 8.57f)
                verticalLineToRelative(0.02f)
                lineToRelative(0.18f, 0.44f)
                lineToRelative(-0.53f, 1.4f)
                lineToRelative(-0.46f, -1.17f)
                horizontalLineTo(3.91f)
                lineToRelative(-0.94f, 2.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, -0.36f)
                lineTo(3.1f, 8.59f)
                verticalLineToRelative(-0.02f)
                lineToRelative(2.43f, -6.25f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 2f)
                close()
                moveTo(4.3f, 8.26f)
                horizontalLineToRelative(3.4f)
                lineTo(6f, 3.88f)
                lineTo(4.3f, 8.26f)
                close()
                moveToRelative(8.17f, -2.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                lineTo(7.15f, 17f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.28f)
                lineToRelative(1.13f, -3f)
                horizontalLineToRelative(5.37f)
                lineToRelative(1.15f, 3f)
                horizontalLineToRelative(-0.37f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-0.56f)
                lineTo(12.47f, 5.32f)
                close()
                moveTo(14.34f, 13f)
                horizontalLineTo(9.72f)
                lineToRelative(2.29f, -6.09f)
                lineTo(14.34f, 13f)
                close()
            }
        }.build()
        return _TextFont20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFont20: ImageVector? = null
