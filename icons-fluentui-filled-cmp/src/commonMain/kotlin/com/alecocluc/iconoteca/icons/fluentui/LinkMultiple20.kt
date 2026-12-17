package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkMultiple20: ImageVector
    get() {
        if (_LinkMultiple20 != null) {
            return _LinkMultiple20!!
        }
        _LinkMultiple20 = ImageVector.Builder(
            name = "LinkMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.74f, 4.89f)
                curveToRelative(-0.15f, 0.47f, -0.25f, 0.97f, -0.26f, 1.48f)
                arcTo(4f, 4f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(15f, 0.13f)
                curveToRelative(-0.01f, 0.51f, -0.1f, 1.01f, -0.26f, 1.48f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 14.5f)
                horizontalLineTo(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 1f, -7.87f)
                close()
            }
        }.build()
        return _LinkMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkMultiple20: ImageVector? = null
