package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditArrowBack16: ImageVector
    get() {
        if (_EditArrowBack16 != null) {
            return _EditArrowBack16!!
        }
        _EditArrowBack16 = ImageVector.Builder(
            name = "EditArrowBack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.24f, 1.76f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.71f, 0f)
                lineTo(2.66f, 9.64f)
                curveToRelative(-0.38f, 0.37f, -0.64f, 0.84f, -0.78f, 1.35f)
                lineToRelative(-0.86f, 3.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.39f, -0.86f)
                curveToRelative(0.36f, -0.1f, 0.69f, -0.25f, 0.98f, -0.46f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.5f, -0.88f)
                curveToRelative(-0.21f, 0.17f, -0.46f, 0.3f, -0.73f, 0.37f)
                lineToRelative(-2.57f, 0.66f)
                lineToRelative(0.66f, -2.57f)
                curveToRelative(0.09f, -0.34f, 0.27f, -0.65f, 0.51f, -0.9f)
                lineTo(5.5f, 8.21f)
                arcTo(5.52f, 5.52f, 0f, false, true, 8.2f, 5.5f)
                lineToRelative(1.55f, -1.54f)
                lineTo(10.8f, 5f)
                curveToRelative(0.65f, 0.03f, 1.27f, 0.18f, 1.84f, 0.42f)
                lineToRelative(-2.18f, -2.18f)
                lineToRelative(0.78f, -0.78f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.29f, 2.3f)
                lineToRelative(-0.74f, 0.73f)
                curveToRelative(0.32f, 0.14f, 0.62f, 0.32f, 0.9f, 0.52f)
                lineToRelative(0.55f, -0.55f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.7f)
                close()
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13f, 12.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.71f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(8.9f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _EditArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowBack16: ImageVector? = null
