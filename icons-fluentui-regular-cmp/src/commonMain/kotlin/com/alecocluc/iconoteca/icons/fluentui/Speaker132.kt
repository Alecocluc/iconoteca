package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker132: ImageVector
    get() {
        if (_Speaker132 != null) {
            return _Speaker132!!
        }
        _Speaker132 = ImageVector.Builder(
            name = "Speaker132",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.87f, 4.72f)
                arcTo(1.25f, 1.25f, 0f, false, true, 18f, 5.6f)
                verticalLineToRelative(20.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.13f, 0.88f)
                lineToRelative(-4.7f, -4.7f)
                arcTo(2f, 2f, 0f, false, false, 9.76f, 22f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(3.76f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, -0.59f)
                lineToRelative(4.7f, -4.7f)
                close()
                moveToRelative(0.13f, 2.7f)
                lineToRelative(-3.41f, 3.4f)
                arcTo(4f, 4f, 0f, false, true, 9.76f, 12f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.76f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineTo(16f, 24.6f)
                verticalLineTo(7.4f)
                close()
                moveToRelative(5.43f, 1.76f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0.25f)
                arcTo(11.53f, 11.53f, 0f, false, true, 25.05f, 16f)
                curveToRelative(0f, 2.24f, -0.77f, 4.44f, -2.24f, 6.57f)
                arcToRelative(1f, 1f, 0f, true, true, -1.64f, -1.14f)
                arcTo(9.54f, 9.54f, 0f, false, false, 23.06f, 16f)
                curveToRelative(0f, -1.76f, -0.6f, -3.56f, -1.88f, -5.43f)
                arcToRelative(1f, 1f, 0f, false, true, 0.25f, -1.4f)
                close()
            }
        }.build()
        return _Speaker132!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker132: ImageVector? = null
