package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageAdd48: ImageVector
    get() {
        if (_ImageAdd48 != null) {
            return _ImageAdd48!!
        }
        _ImageAdd48 = ImageVector.Builder(
            name = "ImageAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-1f, 20f)
                arcTo(13f, 13f, 0f, false, false, 23.96f, 6f)
                horizontalLineToRelative(11.79f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 1.36f, -0.43f, 2.61f, -1.17f, 3.63f)
                lineTo(26.48f, 25.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.95f, 0f)
                lineTo(7.17f, 39.39f)
                arcTo(6.22f, 6.22f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-11.8f)
                arcTo(12.94f, 12.94f, 0f, false, false, 13f, 26f)
                close()
                moveToRelative(21.5f, -8.5f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
                moveTo(39f, 41.09f)
                lineToRelative(-14.3f, -14.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(9f, 41.1f)
                curveToRelative(0.95f, 0.58f, 2.06f, 0.91f, 3.25f, 0.91f)
                horizontalLineToRelative(23.5f)
                curveToRelative(1.2f, 0f, 2.3f, -0.33f, 3.25f, -0.91f)
                close()
            }
        }.build()
        return _ImageAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAdd48: ImageVector? = null
