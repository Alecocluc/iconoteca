package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeleteArrowBack16: ImageVector
    get() {
        if (_DeleteArrowBack16 != null) {
            return _DeleteArrowBack16!!
        }
        _DeleteArrowBack16 = ImageVector.Builder(
            name = "DeleteArrowBack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                horizontalLineToRelative(2f)
                close()
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.56f)
                lineToRelative(-0.24f, 1.7f)
                curveToRelative(-0.3f, -0.16f, -0.62f, -0.3f, -0.95f, -0.42f)
                lineTo(12.43f, 4f)
                horizontalLineTo(3.57f)
                lineToRelative(1.19f, 8.7f)
                curveToRelative(0.1f, 0.75f, 0.74f, 1.3f, 1.49f, 1.3f)
                curveToRelative(0.32f, 0.38f, 0.68f, 0.72f, 1.09f, 1f)
                horizontalLineToRelative(-1.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.47f, -2.16f)
                lineTo(2.57f, 4f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(4.5f, 12f)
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
        return _DeleteArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteArrowBack16: ImageVector? = null
