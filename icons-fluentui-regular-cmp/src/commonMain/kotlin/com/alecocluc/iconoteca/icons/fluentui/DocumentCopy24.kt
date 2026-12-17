package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentCopy24: ImageVector
    get() {
        if (_DocumentCopy24 != null) {
            return _DocumentCopy24!!
        }
        _DocumentCopy24 = ImageVector.Builder(
            name = "DocumentCopy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 4.63f)
                verticalLineTo(17.25f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8.62f)
                curveToRelative(-0.31f, 0.88f, -1.15f, 1.5f, -2.13f, 1.5f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 17.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.98f, 0.63f, -1.81f, 1.5f, -2.12f)
                close()
                moveTo(13.13f, 2f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(4.62f, 4.62f)
                curveToRelative(0.42f, 0.42f, 0.66f, 1f, 0.66f, 1.6f)
                verticalLineToRelative(8.37f)
                curveToRelative(0f, 1.25f, -1.01f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-13f)
                curveTo(6.5f, 3.01f, 7.51f, 2f, 8.75f, 2f)
                horizontalLineToRelative(4.38f)
                close()
                moveTo(13f, 3.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.24f, -2.1f)
                lineTo(13f, 6.76f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(1.5f, 1.06f)
                verticalLineToRelative(2.2f)
                curveToRelative(0f, 0.37f, 0.28f, 0.69f, 0.65f, 0.74f)
                horizontalLineToRelative(2.29f)
                lineTo(14.5f, 4.56f)
                close()
            }
        }.build()
        return _DocumentCopy24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCopy24: ImageVector? = null
