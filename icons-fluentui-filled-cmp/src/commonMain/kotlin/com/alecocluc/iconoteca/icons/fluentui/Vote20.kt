package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Vote20: ImageVector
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
                moveTo(13.5f, 9f)
                horizontalLineToRelative(-1.27f)
                lineToRelative(1.73f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.36f, -1.37f)
                lineTo(11f, 3.13f)
                arcToRelative(1f, 1f, 0f, false, false, -1.37f, 0.37f)
                lineToRelative(-2.5f, 4.33f)
                arcTo(1f, 1f, 0f, false, false, 7.26f, 9f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-3f, -5f)
                lineToRelative(2.6f, 1.5f)
                lineTo(11.08f, 9f)
                horizontalLineTo(9.16f)
                lineTo(8f, 8.33f)
                lineTo(10.5f, 4f)
                close()
                moveToRelative(4.04f, 3f)
                lineToRelative(-0.58f, 1f)
                horizontalLineToRelative(0.54f)
                lineToRelative(2.25f, 3f)
                horizontalLineTo(3.25f)
                lineTo(5.5f, 8f)
                horizontalLineToRelative(0.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, -0.17f)
                lineTo(6.46f, 7f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 0.4f)
                lineToRelative(-2.5f, 3.33f)
                arcToRelative(1f, 1f, 0f, false, false, -0.2f, 0.6f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4.67f)
                arcToRelative(1f, 1f, 0f, false, false, -0.2f, -0.6f)
                lineTo(15.3f, 7.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.76f, -0.4f)
                close()
            }
        }.build()
        return _Vote20!!
    }

@Suppress("ObjectPropertyName")
private var _Vote20: ImageVector? = null
