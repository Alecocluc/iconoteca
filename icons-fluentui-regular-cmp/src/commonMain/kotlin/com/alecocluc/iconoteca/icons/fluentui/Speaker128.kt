package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker128: ImageVector
    get() {
        if (_Speaker128 != null) {
            return _Speaker128!!
        }
        _Speaker128 = ImageVector.Builder(
            name = "Speaker128",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 4.81f)
                curveToRelative(0f, -1.09f, -1.3f, -1.66f, -2.1f, -0.9f)
                lineTo(9.45f, 8.52f)
                curveToRelative(-0.33f, 0.3f, -0.75f, 0.48f, -1.2f, 0.48f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 12.26f)
                verticalLineToRelative(3.49f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.45f, 0f, 0.87f, 0.17f, 1.2f, 0.47f)
                lineToRelative(4.94f, 4.63f)
                curveToRelative(0.8f, 0.74f, 2.1f, 0.18f, 2.1f, -0.92f)
                verticalLineTo(4.81f)
                close()
                moveToRelative(-6.02f, 4.82f)
                lineTo(15f, 5.39f)
                verticalLineToRelative(17.22f)
                lineToRelative(-4.52f, -4.23f)
                curveToRelative(-0.6f, -0.57f, -1.4f, -0.88f, -2.22f, -0.88f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.79f, -1.75f, -1.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.96f, 0.78f, -1.74f, 1.75f, -1.74f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.83f, 0f, 1.62f, -0.32f, 2.22f, -0.88f)
                close()
                moveToRelative(9.87f, -1.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.2f, 0.9f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 0f, 9.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.2f, 0.9f)
                arcToRelative(9.46f, 9.46f, 0f, false, false, 0f, -11.4f)
                close()
            }
        }.build()
        return _Speaker128!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker128: ImageVector? = null
