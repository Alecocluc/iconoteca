package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarArrowBack16: ImageVector
    get() {
        if (_StarArrowBack16 != null) {
            return _StarArrowBack16!!
        }
        _StarArrowBack16 = ImageVector.Builder(
            name = "StarArrowBack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.8f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.6f, 0f)
                lineTo(5.66f, 5.18f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineToRelative(0.92f, -0.48f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -0.46f, -0.89f)
                lineToRelative(-0.74f, 0.39f)
                lineToRelative(0.35f, -2.02f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, 0.14f, -1.76f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.19f, -0.26f)
                lineToRelative(-2.35f, -2.3f)
                lineToRelative(3.25f, -0.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.68f, -0.5f)
                lineTo(8f, 2.73f)
                lineToRelative(1.2f, 2.42f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1.04f, -0.14f)
                lineTo(8.81f, 2.1f)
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
        return _StarArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowBack16: ImageVector? = null
