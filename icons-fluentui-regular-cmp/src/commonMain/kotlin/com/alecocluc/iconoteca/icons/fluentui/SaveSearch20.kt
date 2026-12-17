package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SaveSearch20: ImageVector
    get() {
        if (_SaveSearch20 != null) {
            return _SaveSearch20!!
        }
        _SaveSearch20 = ImageVector.Builder(
            name = "SaveSearch20",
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
                horizontalLineToRelative(-2.88f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3.26f)
                arcToRelative(4.53f, 4.53f, 0f, false, false, -0.91f, -1f)
                horizontalLineToRelative(4.17f)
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
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.76f)
                arcToRelative(4.52f, 4.52f, 0f, false, false, -1f, 0.91f)
                verticalLineTo(5f)
                close()
                moveToRelative(4f, -1f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(3f, 9.5f)
                curveToRelative(0f, 0.79f, -0.26f, 1.51f, -0.7f, 2.1f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.6f, 16.3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 1.4f, -2.8f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
            }
        }.build()
        return _SaveSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _SaveSearch20: ImageVector? = null
