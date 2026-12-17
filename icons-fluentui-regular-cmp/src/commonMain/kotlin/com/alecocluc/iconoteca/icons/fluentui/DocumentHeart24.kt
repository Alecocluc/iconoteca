package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentHeart24: ImageVector
    get() {
        if (_DocumentHeart24 != null) {
            return _DocumentHeart24!!
        }
        _DocumentHeart24 = ImageVector.Builder(
            name = "DocumentHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 20.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7.31f)
                curveToRelative(-0.5f, -0.1f, -1f, -0.13f, -1.5f, -0.08f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.17f)
                curveToRelative(0.52f, 0f, 1.05f, 0.22f, 1.42f, 0.59f)
                lineTo(19.4f, 8.4f)
                arcTo(2f, 2f, 0f, false, true, 20f, 9.83f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.49f)
                lineToRelative(1.5f, -1.5f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-0.62f, -12f)
                lineTo(13.5f, 4.62f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.38f)
                close()
                moveTo(6.48f, 22.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(4.41f, -4.4f)
                arcToRelative(3.47f, 3.47f, 0f, true, false, -4.9f, -4.91f)
                lineToRelative(-0.04f, 0.04f)
                lineToRelative(-0.03f, -0.04f)
                arcToRelative(3.47f, 3.47f, 0f, true, false, -4.9f, 4.9f)
                lineToRelative(4.4f, 4.41f)
                close()
            }
        }.build()
        return _DocumentHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeart24: ImageVector? = null
