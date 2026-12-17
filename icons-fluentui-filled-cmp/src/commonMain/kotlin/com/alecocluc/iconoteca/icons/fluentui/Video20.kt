package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video20: ImageVector
    get() {
        if (_Video20 != null) {
            return _Video20!!
        }
        _Video20 = ImageVector.Builder(
            name = "Video20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
                moveToRelative(14.04f, 7.78f)
                lineTo(14f, 13.37f)
                verticalLineTo(6.63f)
                lineToRelative(2.04f, -1.4f)
                curveToRelative(0.83f, -0.58f, 1.96f, 0.01f, 1.96f, 1.02f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                close()
            }
        }.build()
        return _Video20!!
    }

@Suppress("ObjectPropertyName")
private var _Video20: ImageVector? = null
