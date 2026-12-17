package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocalLanguage20: ImageVector
    get() {
        if (_LocalLanguage20 != null) {
            return _LocalLanguage20!!
        }
        _LocalLanguage20 = ImageVector.Builder(
            name = "LocalLanguage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(1.86f)
                curveTo(13f, 6.03f, 11.83f, 7f, 10.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveTo(12.21f, 8f, 14f, 6.74f, 14f, 4.86f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(7.96f, 5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineTo(4.5f, 14f)
                horizontalLineToRelative(6f)
                lineToRelative(1.54f, 3.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.39f)
                lineToRelative(-1.66f, -3.99f)
                verticalLineToRelative(-0.02f)
                lineToRelative(-3.34f, -8f)
                close()
                moveToRelative(2.12f, 7.7f)
                horizontalLineTo(4.92f)
                lineTo(7.5f, 6.8f)
                lineToRelative(2.58f, 6.2f)
                close()
                moveTo(15.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(16f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _LocalLanguage20!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLanguage20: ImageVector? = null
