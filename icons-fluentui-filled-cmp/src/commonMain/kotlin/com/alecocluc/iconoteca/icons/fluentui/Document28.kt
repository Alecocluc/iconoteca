package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Document28: ImageVector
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
                moveTo(14f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(11.6f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -2.4f, 2.4f)
                horizontalLineTo(6.4f)
                arcTo(2.4f, 2.4f, 0f, false, true, 4f, 23.6f)
                verticalLineTo(4.4f)
                arcTo(2.4f, 2.4f, 0f, false, true, 6.4f, 2f)
                horizontalLineTo(14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 2.48f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(-0.09f, -0.13f, -0.2f, -0.25f, -0.3f, -0.37f)
                lineTo(15.75f, 2.7f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -0.26f, -0.22f)
                close()
            }
        }.build()
        return _Document28!!
    }

@Suppress("ObjectPropertyName")
private var _Document28: ImageVector? = null
