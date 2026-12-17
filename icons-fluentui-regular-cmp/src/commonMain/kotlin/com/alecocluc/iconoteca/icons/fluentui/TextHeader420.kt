package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader420: ImageVector
    get() {
        if (_TextHeader420 != null) {
            return _TextHeader420!!
        }
        _TextHeader420 = ImageVector.Builder(
            name = "TextHeader420",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.71f, 4.23f)
                curveToRelative(0.45f, -0.47f, 1.3f, -0.17f, 1.3f, 0.52f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(-4.32f)
                arcToRelative(1f, 1f, 0f, false, true, -0.83f, -1.56f)
                lineToRelative(4.77f, -7.1f)
                lineToRelative(0.08f, -0.1f)
                close()
                moveTo(9.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2.19f, 8f)
                horizontalLineTo(16f)
                verticalLineTo(5.58f)
                lineTo(11.7f, 12f)
                close()
            }
        }.build()
        return _TextHeader420!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader420: ImageVector? = null
