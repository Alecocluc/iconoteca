package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Image28: ImageVector
    get() {
        if (_Image28 != null) {
            return _Image28!!
        }
        _Image28 = ImageVector.Builder(
            name = "Image28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(6.75f, 4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.36f, 0.09f, 0.7f, 0.24f, 1f)
                lineToRelative(7.86f, -7.68f)
                arcToRelative(2f, 2f, 0f, false, true, 2.8f, 0f)
                lineToRelative(7.86f, 7.68f)
                curveToRelative(0.15f, -0.3f, 0.24f, -0.64f, 0.24f, -1f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(15.43f, 18.8f)
                lineToRelative(-7.83f, -7.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(5.82f, 23.3f)
                curveToRelative(0.28f, 0.13f, 0.6f, 0.2f, 0.93f, 0.2f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.33f, 0f, 0.65f, -0.07f, 0.93f, -0.2f)
                close()
                moveTo(18.5f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _Image28!!
    }

@Suppress("ObjectPropertyName")
private var _Image28: ImageVector? = null
