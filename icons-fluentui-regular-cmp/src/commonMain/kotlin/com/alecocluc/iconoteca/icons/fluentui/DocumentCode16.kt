package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentCode16: ImageVector
    get() {
        if (_DocumentCode16 != null) {
            return _DocumentCode16!!
        }
        _DocumentCode16 = ImageVector.Builder(
            name = "DocumentCode16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.14f, 7.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.62f)
                lineToRelative(-2f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, -0.35f)
                lineToRelative(2f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.62f, -0.34f)
                close()
                moveTo(9.6f, 1f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.91f, 2.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6.42f)
                lineToRelative(0.03f, -0.09f)
                lineToRelative(0.26f, -0.91f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5.4f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.59f)
                close()
                moveTo(10f, 4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.3f)
                lineTo(10f, 2.2f)
                verticalLineToRelative(2.3f)
                close()
                moveTo(2.62f, 8.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0.65f)
                lineToRelative(-1.22f, 1.43f)
                lineToRelative(1.22f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.65f)
                lineToRelative(-1.5f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.65f)
                lineToRelative(1.5f, -1.75f)
                close()
                moveToRelative(6.05f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.05f)
                lineToRelative(1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.65f)
                lineToRelative(-1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.65f)
                lineToRelative(1.22f, -1.42f)
                lineToRelative(-1.22f, -1.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, -0.7f)
                close()
            }
        }.build()
        return _DocumentCode16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCode16: ImageVector? = null
