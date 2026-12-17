package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Markdown24: ImageVector
    get() {
        if (_Markdown24 != null) {
            return _Markdown24!!
        }
        _Markdown24 = ImageVector.Builder(
            name = "Markdown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.97f, 5.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, 0.18f)
                lineToRelative(4.71f, 4.93f)
                lineToRelative(4.7f, -4.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.3f, 0.52f)
                verticalLineToRelative(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7.62f)
                lineToRelative(-3.96f, 4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, 0f)
                lineTo(4f, 7.62f)
                verticalLineToRelative(9.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.3f, 0.19f, -0.58f, 0.47f, -0.7f)
                close()
                moveTo(19.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.69f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.22f, 1.22f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Markdown24!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown24: ImageVector? = null
