package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditArrowBack20: ImageVector
    get() {
        if (_EditArrowBack20 != null) {
            return _EditArrowBack20!!
        }
        _EditArrowBack20 = ImageVector.Builder(
            name = "EditArrowBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-0.66f, 0.67f)
                lineToRelative(-4.2f, -4.2f)
                lineToRelative(0.66f, -0.68f)
                close()
                moveToRelative(-1.38f, 1.38f)
                lineToRelative(-8f, 8f)
                curveToRelative(-0.32f, 0.33f, -0.55f, 0.74f, -0.65f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.87f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.34f, 1.24f, -0.68f)
                lineTo(8.2f, 16f)
                arcTo(5.5f, 5.5f, 0f, false, true, 15f, 9.2f)
                lineToRelative(0.75f, -0.74f)
                lineToRelative(-4.2f, -4.21f)
                close()
                moveTo(13.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16f, 16.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _EditArrowBack20!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowBack20: ImageVector? = null
