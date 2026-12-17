package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocalLanguage16: ImageVector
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
                moveTo(12.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-5f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.41f, -0.16f, 0.7f, -0.4f, 0.9f)
                curveToRelative(-0.25f, 0.22f, -0.63f, 0.35f, -1.1f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(2.7f, 2.7f, 0f, false, false, 1.74f, -0.57f)
                curveToRelative(0.48f, -0.4f, 0.76f, -0.98f, 0.76f, -1.68f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                close()
                moveTo(6.45f, 5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-3.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineTo(4.14f, 11f)
                horizontalLineToRelative(3.72f)
                lineToRelative(1.18f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, -0.4f)
                lineToRelative(-3.5f, -8f)
                close()
                moveToRelative(0.97f, 4.7f)
                horizontalLineTo(4.58f)
                lineTo(6f, 6.75f)
                lineTo(7.42f, 10f)
                close()
            }
        }.build()
        return _LocalLanguage16!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLanguage16: ImageVector? = null
