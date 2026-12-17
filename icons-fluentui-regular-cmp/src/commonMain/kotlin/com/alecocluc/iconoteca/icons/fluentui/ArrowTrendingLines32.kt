package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingLines32: ImageVector
    get() {
        if (_ArrowTrendingLines32 != null) {
            return _ArrowTrendingLines32!!
        }
        _ArrowTrendingLines32 = ImageVector.Builder(
            name = "ArrowTrendingLines32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 23f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(7f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(7f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(7f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(2f, -11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(13f, 10.4f)
                lineToRelative(-7.29f, 7.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.41f, -1.42f)
                lineToRelative(8f, -8f)
                curveToRelative(0.2f, -0.18f, 0.43f, -0.29f, 0.7f, -0.29f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(4.3f, 4.29f)
                lineTo(25.6f, 5f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _ArrowTrendingLines32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingLines32: ImageVector? = null
