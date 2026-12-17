package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentCube24: ImageVector
    get() {
        if (_DocumentCube24 != null) {
            return _DocumentCube24!!
        }
        _DocumentCube24 = ImageVector.Builder(
            name = "DocumentCube24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7.7f)
                lineToRelative(0.88f, -0.44f)
                curveToRelative(0.2f, -0.1f, 0.4f, -0.17f, 0.62f, -0.21f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6.11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.27f, 1.49f)
                lineToRelative(-0.02f, 0.01f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.83f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(13.6f, 2.6f)
                arcTo(2f, 2f, 0f, false, false, 12.17f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(11.38f, 6.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.62f)
                lineToRelative(3.88f, 3.88f)
                close()
                moveToRelative(-10.7f, 3.66f)
                lineToRelative(3.5f, 1.75f)
                curveToRelative(0.5f, 0.25f, 0.82f, 0.77f, 0.82f, 1.34f)
                verticalLineToRelative(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.83f, 1.34f)
                lineToRelative(-3.5f, 1.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, 0f)
                lineToRelative(-3.5f, -1.75f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 19.75f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.57f, 0.32f, -1.09f, 0.83f, -1.34f)
                lineToRelative(3.5f, -1.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.34f, 0f)
                close()
                moveToRelative(-3.46f, 2.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.44f, 0.89f)
                lineTo(5.5f, 17.3f)
                verticalLineToRelative(3.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3.2f)
                lineToRelative(2.72f, -1.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.44f, -0.9f)
                lineTo(6f, 16.45f)
                lineToRelative(-2.78f, -1.4f)
                close()
            }
        }.build()
        return _DocumentCube24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCube24: ImageVector? = null
