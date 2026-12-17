package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Document28: ImageVector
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
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineTo(14f)
                verticalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 23.5f)
                verticalLineToRelative(-19f)
                close()
                moveTo(22.96f, 11f)
                horizontalLineTo(16.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15f, 9.5f)
                verticalLineTo(3.04f)
                curveToRelative(0.28f, 0.06f, 0.53f, 0.2f, 0.73f, 0.4f)
                lineToRelative(6.83f, 6.83f)
                curveToRelative(0.2f, 0.2f, 0.34f, 0.45f, 0.4f, 0.73f)
                close()
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11.33f)
                curveToRelative(0f, -0.66f, -0.26f, -1.3f, -0.73f, -1.77f)
                lineToRelative(-6.83f, -6.83f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.67f, 2f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _Document28!!
    }

@Suppress("ObjectPropertyName")
private var _Document28: ImageVector? = null
