package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vote20: ImageVector
    get() {
        if (_Vote20 != null) {
            return _Vote20!!
        }
        _Vote20 = ImageVector.Builder(
            name = "Vote20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.23f, 9f)
                horizontalLineToRelative(1.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.76f)
                arcToRelative(1f, 1f, 0f, false, true, -0.13f, -1.17f)
                lineToRelative(2.5f, -4.33f)
                arcTo(1f, 1f, 0f, false, true, 11f, 3.13f)
                lineToRelative(2.6f, 1.5f)
                arcTo(1f, 1f, 0f, false, true, 13.96f, 6f)
                lineToRelative(-1.73f, 3f)
                close()
                moveToRelative(0.87f, -3.5f)
                lineTo(10.5f, 4f)
                lineTo(8f, 8.33f)
                lineTo(9.16f, 9f)
                horizontalLineToRelative(1.92f)
                lineToRelative(2.02f, -3.5f)
                close()
                moveToRelative(0.86f, 2.5f)
                lineToRelative(0.58f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.76f, 0.4f)
                lineToRelative(2.5f, 3.33f)
                arcToRelative(1f, 1f, 0f, false, true, 0.2f, 0.6f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0.2f, -0.6f)
                lineTo(4.7f, 7.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, -0.4f)
                horizontalLineToRelative(0.96f)
                lineToRelative(-0.48f, 0.83f)
                arcToRelative(1f, 1f, 0f, false, false, -0.07f, 0.17f)
                horizontalLineTo(5.5f)
                lineToRelative(-2.25f, 3f)
                horizontalLineToRelative(13.5f)
                lineTo(14.5f, 8f)
                horizontalLineToRelative(-0.54f)
                close()
                moveTo(3f, 16f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-4f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _Vote20!!
    }

@Suppress("ObjectPropertyName")
private var _Vote20: ImageVector? = null
