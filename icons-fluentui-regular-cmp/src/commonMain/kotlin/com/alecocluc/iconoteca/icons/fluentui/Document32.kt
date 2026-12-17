package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Document32: ImageVector
    get() {
        if (_Document32 != null) {
            return _Document32!!
        }
        _Document32 = ImageVector.Builder(
            name = "Document32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-5.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 16f, 9.75f)
                verticalLineTo(4f)
                horizontalLineTo(8.25f)
                curveTo(7.56f, 4f, 7f, 4.56f, 7f, 5.25f)
                close()
                moveTo(24.59f, 11f)
                lineTo(18f, 4.41f)
                verticalLineToRelative(5.34f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.34f)
                close()
                moveTo(27f, 26.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(8.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5f, 26.75f)
                verticalLineTo(5.25f)
                curveTo(5f, 3.45f, 6.46f, 2f, 8.25f, 2f)
                horizontalLineToRelative(8.82f)
                curveToRelative(0.86f, 0f, 1.69f, 0.34f, 2.3f, 0.95f)
                lineToRelative(6.68f, 6.68f)
                curveToRelative(0.6f, 0.61f, 0.95f, 1.44f, 0.95f, 2.3f)
                verticalLineToRelative(14.82f)
                close()
            }
        }.build()
        return _Document32!!
    }

@Suppress("ObjectPropertyName")
private var _Document32: ImageVector? = null
