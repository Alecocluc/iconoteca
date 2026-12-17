package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Lightbulb32: ImageVector
    get() {
        if (_Lightbulb32 != null) {
            return _Lightbulb32!!
        }
        _Lightbulb32 = ImageVector.Builder(
            name = "Lightbulb32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 13.3f, 5.99f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -1.25f, 2.03f)
                lineToRelative(-0.7f, 2.98f)
                horizontalLineToRelative(-6.7f)
                lineToRelative(-0.7f, -2.98f)
                curveToRelative(-0.2f, -0.85f, -0.69f, -1.53f, -1.26f, -2.03f)
                arcTo(7.98f, 7.98f, 0f, false, true, 8f, 12f)
                close()
                moveToRelative(5.1f, 13f)
                horizontalLineToRelative(5.8f)
                lineToRelative(-0.43f, 1.84f)
                arcTo(1.5f, 1.5f, 0f, false, true, 17.01f, 28f)
                horizontalLineTo(15f)
                curveToRelative(-0.7f, 0f, -1.3f, -0.48f, -1.46f, -1.16f)
                lineTo(13.1f, 25f)
                close()
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6.64f, 17.48f)
                curveToRelative(0.35f, 0.3f, 0.57f, 0.65f, 0.64f, 0.99f)
                lineToRelative(1.58f, 6.82f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.4f, 2.71f)
                horizontalLineToRelative(2.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.41f, -2.71f)
                lineTo(22f, 20.47f)
                curveToRelative(0.07f, -0.34f, 0.3f, -0.68f, 0.64f, -0.99f)
                arcTo(10f, 10f, 0f, false, false, 16f, 2f)
                close()
            }
        }.build()
        return _Lightbulb32!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb32: ImageVector? = null
