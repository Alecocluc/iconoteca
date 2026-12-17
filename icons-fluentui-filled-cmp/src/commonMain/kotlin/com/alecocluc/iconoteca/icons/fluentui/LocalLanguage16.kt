package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocalLanguage16: ImageVector
    get() {
        if (_LocalLanguage16 != null) {
            return _LocalLanguage16!!
        }
        _LocalLanguage16 = ImageVector.Builder(
            name = "LocalLanguage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.39f, -0.1f, 0.68f, -0.23f, 0.86f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, -0.51f, 0.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(0.74f, 0f, 1.34f, -0.33f, 1.72f, -0.86f)
                curveToRelative(0.37f, -0.5f, 0.52f, -1.13f, 0.52f, -1.74f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(6.7f, 4.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.25f, 8.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.56f)
                lineToRelative(0.8f, -2.03f)
                horizontalLineToRelative(3.5f)
                lineToRelative(0.8f, 2.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.54f)
                lineTo(6.7f, 4.73f)
                close()
                moveTo(7.16f, 10f)
                horizontalLineTo(4.83f)
                lineTo(6f, 7.05f)
                lineTo(7.16f, 10f)
                close()
                moveToRelative(5.59f, -8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _LocalLanguage16!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLanguage16: ImageVector? = null
