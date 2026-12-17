package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Home20: ImageVector
    get() {
        if (_Home20 != null) {
            return _Home20!!
        }
        _Home20 = ImageVector.Builder(
            name = "Home20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.94f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.69f, 0.5f, 1.12f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, 0.18f, -0.84f, 0.5f, -1.12f)
                lineTo(9f, 2.39f)
                close()
                moveToRelative(1.33f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineToRelative(-5.5f, 4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.38f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.38f)
                lineToRelative(-5.5f, -4.94f)
                close()
            }
        }.build()
        return _Home20!!
    }

@Suppress("ObjectPropertyName")
private var _Home20: ImageVector? = null
