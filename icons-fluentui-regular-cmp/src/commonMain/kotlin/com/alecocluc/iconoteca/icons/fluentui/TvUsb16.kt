package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TvUsb16: ImageVector
    get() {
        if (_TvUsb16 != null) {
            return _TvUsb16!!
        }
        _TvUsb16 = ImageVector.Builder(
            name = "TvUsb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.18f)
                arcToRelative(2f, 2f, 0f, false, true, -0.18f, -0.82f)
                verticalLineTo(10f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, 0.82f, 0.18f)
                arcTo(2f, 2f, 0f, false, false, 12f, 3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0.5f, 9f)
                horizontalLineToRelative(4.34f)
                lineToRelative(0.66f, 0.91f)
                verticalLineTo(13f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(10f, 6f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.18f)
                curveToRelative(0f, 0.2f, 0.07f, 0.41f, 0.19f, 0.58f)
                lineToRelative(1.31f, 1.83f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1.4f)
                lineToRelative(1.3f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 0.2f, -0.6f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(3f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _TvUsb16!!
    }

@Suppress("ObjectPropertyName")
private var _TvUsb16: ImageVector? = null
