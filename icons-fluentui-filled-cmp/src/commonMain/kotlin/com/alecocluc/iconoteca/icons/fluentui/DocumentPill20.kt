package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPill20: ImageVector
    get() {
        if (_DocumentPill20 != null) {
            return _DocumentPill20!!
        }
        _DocumentPill20 = ImageVector.Builder(
            name = "DocumentPill20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.91f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -2.06f, 1.03f)
                lineToRelative(-4f, 4f)
                arcTo(3.62f, 3.62f, 0f, false, false, 9.2f, 18f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-13f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveToRelative(7.35f, 8.4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.7f, 0f)
                lineToRelative(-4f, 4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 3.7f, 3.7f)
                lineToRelative(4f, -4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.7f)
                close()
                moveToRelative(-3f, 0.7f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.3f, 2.3f)
                lineTo(16f, 15.29f)
                lineTo(13.7f, 13f)
                lineToRelative(1.65f, -1.65f)
                close()
                moveToRelative(-1.5f, 4.3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _DocumentPill20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPill20: ImageVector? = null
