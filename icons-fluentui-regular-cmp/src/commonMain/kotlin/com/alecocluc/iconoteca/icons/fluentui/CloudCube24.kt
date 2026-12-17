package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudCube24: ImageVector
    get() {
        if (_CloudCube24 != null) {
            return _CloudCube24!!
        }
        _CloudCube24 = ImageVector.Builder(
            name = "CloudCube24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.25f)
                lineToRelative(0.01f, 0.25f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcTo(6f, 6f, 0f, false, true, 17.92f, 9f)
                curveToRelative(-0.36f, 0.01f, -0.71f, 0.1f, -1.04f, 0.26f)
                lineToRelative(-0.41f, 0.21f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 5.5f)
                close()
                moveToRelative(10.17f, 6.4f)
                lineToRelative(-3.5f, -1.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0f)
                lineToRelative(-3.5f, 1.75f)
                curveToRelative(-0.5f, 0.25f, -0.83f, 0.77f, -0.83f, 1.34f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.57f, 0.32f, 1.09f, 0.83f, 1.34f)
                lineToRelative(3.5f, 1.75f)
                curveToRelative(0.42f, 0.22f, 0.92f, 0.22f, 1.34f, 0f)
                lineToRelative(3.5f, -1.75f)
                curveToRelative(0.5f, -0.25f, 0.83f, -0.77f, 0.83f, -1.34f)
                verticalLineToRelative(-4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.83f, -1.34f)
                close()
                moveToRelative(-7.62f, 1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, -0.23f)
                lineToRelative(2.78f, 1.4f)
                lineToRelative(2.78f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.44f, 0.9f)
                lineTo(18.5f, 15.3f)
                verticalLineToRelative(3.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3.2f)
                lineToRelative(-2.72f, -1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.23f, -0.67f)
                close()
            }
        }.build()
        return _CloudCube24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCube24: ImageVector? = null
