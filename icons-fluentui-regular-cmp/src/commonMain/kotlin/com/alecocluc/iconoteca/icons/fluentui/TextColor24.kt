package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextColor24: ImageVector
    get() {
        if (_TextColor24 != null) {
            return _TextColor24!!
        }
        _TextColor24 = ImageVector.Builder(
            name = "TextColor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 15f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 22f, 3f, 21f, 3f, 19.75f)
                verticalLineToRelative(-2.5f)
                curveTo(3f, 16.01f, 4f, 15f, 5.25f, 15f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-13.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                close()
                moveTo(12f, 2f)
                curveToRelative(0.3f, 0f, 0.58f, 0.19f, 0.7f, 0.47f)
                lineToRelative(3.75f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineToRelative(-1f, -2.53f)
                horizontalLineTo(9.94f)
                lineToRelative(-1f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.39f, -0.56f)
                lineToRelative(3.75f, -9.5f)
                lineToRelative(0.05f, -0.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(-1.46f, 6.5f)
                horizontalLineToRelative(2.92f)
                lineTo(12f, 4.8f)
                lineToRelative(-1.46f, 3.7f)
                close()
            }
        }.build()
        return _TextColor24!!
    }

@Suppress("ObjectPropertyName")
private var _TextColor24: ImageVector? = null
