package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageProhibited28: ImageVector
    get() {
        if (_ImageProhibited28 != null) {
            return _ImageProhibited28!!
        }
        _ImageProhibited28 = ImageVector.Builder(
            name = "ImageProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.65f, 15.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineToRelative(8.95f, 8.75f)
                curveToRelative(-0.59f, 0.39f, -1.3f, 0.61f, -2.05f, 0.61f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.76f, 0f, -1.46f, -0.22f, -2.05f, -0.61f)
                lineToRelative(8.95f, -8.75f)
                close()
                moveTo(21.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.77f, -0.23f, 1.49f, -0.63f, 2.08f)
                lineToRelative(-8.97f, -8.76f)
                arcToRelative(2f, 2f, 0f, false, false, -2.8f, 0f)
                lineToRelative(-8.97f, 8.76f)
                curveToRelative(-0.4f, -0.6f, -0.63f, -1.3f, -0.63f, -2.08f)
                verticalLineTo(13.5f)
                arcTo(7.5f, 7.5f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(7.75f)
                close()
                moveTo(18.5f, 7.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveTo(7.5f, 1f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveTo(4.53f, 11.53f)
                arcToRelative(5f, 5f, 0f, false, false, 7f, -7f)
                lineToRelative(-7f, 7f)
                close()
                moveTo(7.5f, 2.5f)
                arcToRelative(5f, 5f, 0f, false, false, -4.03f, 7.97f)
                lineToRelative(7f, -7f)
                arcTo(4.98f, 4.98f, 0f, false, false, 7.5f, 2.5f)
                close()
            }
        }.build()
        return _ImageProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageProhibited28: ImageVector? = null
