package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LogoDev: ImageVector
    get() {
        if (_LogoDev != null) {
            return _LogoDev!!
        }
        _LogoDev = ImageVector.Builder(
            name = "LogoDev",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(7.68f, 14.98f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.71f)
                curveToRelative(1.28f, 0f, 1.71f, 1.03f, 1.71f, 1.71f)
                verticalLineToRelative(2.56f)
                curveToRelative(0f, 0.68f, -0.42f, 1.71f, -1.74f, 1.71f)
                close()
                moveToRelative(4.7f, -3.52f)
                verticalLineToRelative(1.07f)
                horizontalLineTo(11.2f)
                verticalLineToRelative(1.39f)
                horizontalLineToRelative(1.93f)
                verticalLineToRelative(1.07f)
                horizontalLineToRelative(-2.25f)
                curveToRelative(-0.4f, 0.01f, -0.74f, -0.31f, -0.75f, -0.71f)
                verticalLineTo(9.75f)
                curveToRelative(-0.01f, -0.4f, 0.31f, -0.74f, 0.71f, -0.75f)
                horizontalLineToRelative(2.28f)
                verticalLineToRelative(1.07f)
                horizontalLineTo(11.2f)
                verticalLineToRelative(1.39f)
                horizontalLineToRelative(1.18f)
                close()
                moveToRelative(4.5f, 2.77f)
                curveToRelative(-0.48f, 1.11f, -1.33f, 0.89f, -1.71f, 0f)
                lineTo(13.77f, 9f)
                horizontalLineToRelative(1.18f)
                lineToRelative(1.07f, 4.11f)
                lineTo(17.09f, 9f)
                horizontalLineToRelative(1.18f)
                lineToRelative(-1.39f, 5.23f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.77f, 10.12f)
                horizontalLineToRelative(-0.63f)
                verticalLineToRelative(3.77f)
                horizontalLineToRelative(0.63f)
                curveToRelative(0.14f, 0f, 0.28f, -0.05f, 0.42f, -0.16f)
                curveToRelative(0.14f, -0.1f, 0.21f, -0.26f, 0.21f, -0.47f)
                verticalLineToRelative(-2.52f)
                curveToRelative(0f, -0.21f, -0.07f, -0.37f, -0.21f, -0.47f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, -0.42f, -0.15f)
                close()
            }
        }.build()
        return _LogoDev!!
    }

@Suppress("ObjectPropertyName")
private var _LogoDev: ImageVector? = null
