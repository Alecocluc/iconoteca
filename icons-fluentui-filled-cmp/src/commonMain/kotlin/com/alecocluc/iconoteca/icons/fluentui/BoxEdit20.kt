package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxEdit20: ImageVector
    get() {
        if (_BoxEdit20 != null) {
            return _BoxEdit20!!
        }
        _BoxEdit20 = ImageVector.Builder(
            name = "BoxEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.42f, 5f)
                lineTo(14.38f, 6.2f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(1.82f, -0.73f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.13f, 0.06f, 0.25f, 0.13f, 0.36f, 0.21f)
                close()
                moveTo(10f, 7.95f)
                lineToRelative(3.03f, -1.21f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(-2.59f, 1.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.36f, 0.21f)
                lineTo(10f, 7.96f)
                close()
                moveToRelative(-7.96f, -2.1f)
                curveToRelative(-0.03f, 0.1f, -0.04f, 0.2f, -0.04f, 0.32f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                lineToRelative(0.36f, 0.12f)
                lineToRelative(0.37f, -1.49f)
                lineToRelative(0.07f, -0.23f)
                verticalLineTo(8.84f)
                lineTo(2.04f, 5.85f)
                close()
                moveTo(18f, 6.17f)
                verticalLineToRelative(2.95f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -2.9f, 0.71f)
                lineToRelative(-4.6f, 4.6f)
                verticalLineToRelative(-5.6f)
                lineToRelative(7.46f, -2.99f)
                curveToRelative(0.03f, 0.1f, 0.04f, 0.22f, 0.04f, 0.33f)
                close()
                moveToRelative(-7.02f, 9.2f)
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
        return _BoxEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _BoxEdit20: ImageVector? = null
