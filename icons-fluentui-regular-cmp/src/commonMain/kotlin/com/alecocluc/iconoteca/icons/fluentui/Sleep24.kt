package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sleep24: ImageVector
    get() {
        if (_Sleep24 != null) {
            return _Sleep24!!
        }
        _Sleep24 = ImageVector.Builder(
            name = "Sleep24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.38f, 3.03f)
                arcToRelative(9f, 9f, 0f, true, true, -7.9f, 14.1f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0.32f, -1.02f)
                curveToRelative(3.4f, -1.21f, 5.21f, -2.62f, 6.27f, -4.63f)
                curveToRelative(1.1f, -2.12f, 1.4f, -4.44f, 0.62f, -7.62f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0.69f, -0.83f)
                close()
                moveToRelative(1f, 1.63f)
                lineToRelative(0.07f, 0.4f)
                curveToRelative(0.42f, 2.7f, 0.07f, 4.97f, -1.06f, 7.12f)
                curveToRelative(-1.14f, 2.18f, -3f, 3.7f, -6.01f, 4.94f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 7.68f, -12.29f)
                lineToRelative(-0.34f, -0.09f)
                lineToRelative(-0.33f, -0.08f)
                close()
                moveToRelative(-3.39f, -1f)
                lineToRelative(0.01f, 0.1f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, true, true, -1.5f, -1.94f)
                verticalLineToRelative(-2.3f)
                lineTo(6f, 5.83f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, true, true, -1.5f, -1.94f)
                verticalLineTo(5.27f)
                curveToRelative(0f, -0.3f, 0.17f, -0.55f, 0.43f, -0.68f)
                lineToRelative(0.1f, -0.03f)
                lineToRelative(5f, -1.53f)
                curveToRelative(0.42f, -0.12f, 0.84f, 0.13f, 0.95f, 0.53f)
                lineToRelative(0.01f, 0.1f)
                close()
            }
        }.build()
        return _Sleep24!!
    }

@Suppress("ObjectPropertyName")
private var _Sleep24: ImageVector? = null
