package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crown24: ImageVector
    get() {
        if (_Crown24 != null) {
            return _Crown24!!
        }
        _Crown24 = ImageVector.Builder(
            name = "Crown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 17f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, -12f)
                arcToRelative(2f, 2f, 0f, false, true, -0.54f, 1.37f)
                lineToRelative(2.62f, 3.28f)
                curveToRelative(0.07f, 0.1f, 0.2f, 0.12f, 0.3f, 0.07f)
                lineToRelative(2.66f, -1.33f)
                arcToRelative(2f, 2f, 0f, true, true, 2.4f, 1.56f)
                lineToRelative(-1.8f, 9.62f)
                arcTo(1.75f, 1.75f, 0f, false, true, 17.92f, 21f)
                horizontalLineTo(6.08f)
                curveToRelative(-0.84f, 0f, -1.56f, -0.6f, -1.72f, -1.43f)
                lineToRelative(-1.8f, -9.62f)
                arcToRelative(2f, 2f, 0f, true, true, 2.4f, -1.56f)
                lineToRelative(2.65f, 1.33f)
                curveToRelative(0.1f, 0.05f, 0.24f, 0.02f, 0.3f, -0.07f)
                lineToRelative(2.63f, -3.28f)
                arcTo(2f, 2f, 0f, false, true, 12f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineToRelative(-0.04f)
                lineTo(9.1f, 10.59f)
                curveToRelative(-0.51f, 0.64f, -1.41f, 0.84f, -2.15f, 0.47f)
                lineToRelative(-2.81f, -1.4f)
                arcToRelative(2f, 2f, 0f, false, true, -0.1f, 0.05f)
                lineToRelative(1.8f, 9.59f)
                curveToRelative(0.03f, 0.11f, 0.13f, 0.2f, 0.25f, 0.2f)
                horizontalLineToRelative(11.84f)
                curveToRelative(0.12f, 0f, 0.22f, -0.09f, 0.25f, -0.2f)
                lineToRelative(1.8f, -9.59f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, -0.1f, -0.06f)
                lineToRelative(-2.81f, 1.4f)
                curveToRelative(-0.74f, 0.38f, -1.64f, 0.18f, -2.15f, -0.46f)
                lineTo(12.04f, 7f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _Crown24!!
    }

@Suppress("ObjectPropertyName")
private var _Crown24: ImageVector? = null
