package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarCheckmark28: ImageVector
    get() {
        if (_StarCheckmark28 != null) {
            return _StarCheckmark28!!
        }
        _StarCheckmark28 = ImageVector.Builder(
            name = "StarCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.3f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-2.69f, 5.46f)
                lineToRelative(-6.02f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.48f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.02f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, 2.1f, 1.52f)
                lineToRelative(4.55f, -2.39f)
                arcTo(7.53f, 7.53f, 0f, false, true, 13f, 20.5f)
                verticalLineToRelative(-0.02f)
                lineTo(8.01f, 23.1f)
                lineToRelative(1.02f, -5.92f)
                curveToRelative(0.08f, -0.47f, -0.08f, -0.95f, -0.42f, -1.28f)
                lineToRelative(-4.3f, -4.2f)
                lineToRelative(5.94f, -0.86f)
                curveToRelative(0.47f, -0.07f, 0.88f, -0.36f, 1.1f, -0.8f)
                lineTo(14f, 4.67f)
                lineToRelative(2.66f, 5.39f)
                curveToRelative(0.21f, 0.43f, 0.62f, 0.72f, 1.1f, 0.8f)
                lineToRelative(5.93f, 0.85f)
                lineToRelative(-1.52f, 1.49f)
                curveToRelative(0.56f, 0.12f, 1.09f, 0.31f, 1.58f, 0.55f)
                lineToRelative(1.06f, -1.03f)
                curveToRelative(0.86f, -0.84f, 0.39f, -2.3f, -0.8f, -2.48f)
                lineToRelative(-6.02f, -0.87f)
                lineToRelative(-2.69f, -5.45f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-2.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _StarCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _StarCheckmark28: ImageVector? = null
