package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Document24: ImageVector
    get() {
        if (_Document24 != null) {
            return _Document24!!
        }
        _Document24 = ImageVector.Builder(
            name = "Document24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                close()
                moveToRelative(15f, 5.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, -0.16f)
                arcToRelative(2f, 2f, 0f, false, false, -0.58f, -1.17f)
                lineTo(13.8f, 2.59f)
                arcTo(2f, 2f, 0f, false, false, 12.38f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.54f)
                close()
                moveToRelative(-7f, -6.32f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 0.07f)
                lineToRelative(5.62f, 5.62f)
                arcToRelative(1f, 1f, 0f, false, true, 0.07f, 0.09f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3.22f)
                close()
            }
        }.build()
        return _Document24!!
    }

@Suppress("ObjectPropertyName")
private var _Document24: ImageVector? = null
