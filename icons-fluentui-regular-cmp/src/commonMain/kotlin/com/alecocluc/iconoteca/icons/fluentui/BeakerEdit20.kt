package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BeakerEdit20: ImageVector
    get() {
        if (_BeakerEdit20 != null) {
            return _BeakerEdit20!!
        }
        _BeakerEdit20 = ImageVector.Builder(
            name = "BeakerEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.68f)
                curveToRelative(0f, 0.58f, 0.15f, 1.15f, 0.42f, 1.66f)
                lineToRelative(0.41f, 0.77f)
                lineToRelative(-0.73f, 0.74f)
                lineToRelative(-0.56f, -1.03f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12f, 8.68f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.69f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.54f, 2.13f)
                lineTo(6.82f, 12f)
                horizontalLineToRelative(6.12f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(6.28f)
                lineToRelative(-1.22f, 2.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.74f)
                horizontalLineToRelative(3.97f)
                lineToRelative(-0.04f, 0.16f)
                lineToRelative(-0.21f, 0.84f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, -2.21f)
                lineToRelative(2.4f, -4.44f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.41f, -1.66f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-3.02f, 12.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _BeakerEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerEdit20: ImageVector? = null
