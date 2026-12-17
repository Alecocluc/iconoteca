package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.News24: ImageVector
    get() {
        if (_News24 != null) {
            return _News24!!
        }
        _News24 = ImageVector.Builder(
            name = "News24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.75f, 4f)
                curveToRelative(1.2f, 0f, 2.17f, 0.93f, 2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.09f)
                verticalLineTo(7.01f)
                curveToRelative(1.07f, 0.12f, 1.92f, 1f, 2f, 2.08f)
                verticalLineToRelative(7.66f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.24f)
                lineTo(4.25f, 4f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(-7.5f, 7f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.33f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(6f, 3.5f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(-6.75f, -2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(6.75f, -1.5f)
                horizontalLineToRelative(-2.5f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                lineToRelative(2.5f, -0.01f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(-9.5f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(9.5f)
                lineToRelative(0.1f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
            }
        }.build()
        return _News24!!
    }

@Suppress("ObjectPropertyName")
private var _News24: ImageVector? = null
