package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Collections20: ImageVector
    get() {
        if (_Collections20 != null) {
            return _Collections20!!
        }
        _Collections20 = ImageVector.Builder(
            name = "Collections20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 9.33f)
                verticalLineToRelative(6.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.33f, 2.5f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.66f)
                verticalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.34f, 7f)
                horizontalLineToRelative(6.16f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.4f)
                verticalLineTo(12f)
                horizontalLineTo(9.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.6f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.98f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineTo(13f)
                verticalLineTo(9.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.4f)
                close()
                moveToRelative(0.16f, -5.3f)
                lineToRelative(0.05f, 0.15f)
                lineTo(13.3f, 6f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 2.82f)
                verticalLineTo(14.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.3f, -1.69f)
                lineToRelative(-0.06f, -0.17f)
                lineToRelative(-1.55f, -5.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.6f, -3f)
                lineToRelative(0.16f, -0.05f)
                lineToRelative(5.8f, -1.56f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.96f, 1.46f)
                lineToRelative(0.05f, 0.15f)
                close()
            }
        }.build()
        return _Collections20!!
    }

@Suppress("ObjectPropertyName")
private var _Collections20: ImageVector? = null
