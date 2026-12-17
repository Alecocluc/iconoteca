package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrendingLines28: ImageVector
    get() {
        if (_ArrowTrendingLines28 != null) {
            return _ArrowTrendingLines28!!
        }
        _ArrowTrendingLines28 = ImageVector.Builder(
            name = "ArrowTrendingLines28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(1f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(12f, 9.4f)
                lineToRelative(-6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(7f, -7f)
                lineToRelative(0.07f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineTo(16f, 10.6f)
                lineTo(21.59f, 5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _ArrowTrendingLines28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingLines28: ImageVector? = null
