package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Document28: ImageVector
    get() {
        if (_Document28 != null) {
            return _Document28!!
        }
        _Document28 = ImageVector.Builder(
            name = "Document28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.4f, 2f)
                arcTo(2.4f, 2.4f, 0f, false, false, 4f, 4.4f)
                verticalLineToRelative(19.2f)
                arcTo(2.4f, 2.4f, 0f, false, false, 6.4f, 26f)
                horizontalLineToRelative(15.2f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 2.4f, -2.4f)
                verticalLineTo(11.58f)
                curveToRelative(0f, -0.73f, -0.29f, -1.43f, -0.8f, -1.95f)
                lineTo(16.25f, 2.7f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -1.7f, -0.7f)
                horizontalLineTo(6.4f)
                close()
                moveToRelative(-0.9f, 2.4f)
                curveToRelative(0f, -0.5f, 0.4f, -0.9f, 0.9f, -0.9f)
                horizontalLineTo(14f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(11.6f)
                curveToRelative(0f, 0.5f, -0.4f, 0.9f, -0.9f, 0.9f)
                horizontalLineTo(6.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -0.9f, -0.9f)
                verticalLineTo(4.4f)
                close()
                moveToRelative(16.44f, 6.1f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.06f)
                lineToRelative(6.44f, 6.44f)
                close()
            }
        }.build()
        return _Document28!!
    }

@Suppress("ObjectPropertyName")
private var _Document28: ImageVector? = null
