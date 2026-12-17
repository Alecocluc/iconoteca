package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Save20: ImageVector
    get() {
        if (_Save20 != null) {
            return _Save20!!
        }
        _Save20 = ImageVector.Builder(
            name = "Save20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8.38f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(1.62f, 1.62f)
                arcTo(2f, 2f, 0f, false, true, 17f, 6.62f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, -0.7f)
                lineTo(14.1f, 4.28f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, -0.29f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 6.5f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(2f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7f, 12f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _Save20!!
    }

@Suppress("ObjectPropertyName")
private var _Save20: ImageVector? = null
