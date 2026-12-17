package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pentagon20: ImageVector
    get() {
        if (_Pentagon20 != null) {
            return _Pentagon20!!
        }
        _Pentagon20 = ImageVector.Builder(
            name = "Pentagon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.4f, 1.65f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.36f, 0f)
                lineToRelative(5.43f, 4.99f)
                curveToRelative(0.73f, 0.67f, 1f, 1.7f, 0.68f, 2.64f)
                lineToRelative(-2.03f, 6.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.36f, 1.7f)
                horizontalLineTo(6.65f)
                curveToRelative(-1.05f, 0f, -2f, -0.66f, -2.35f, -1.65f)
                lineTo(2.15f, 9.4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.67f, -2.7f)
                lineTo(8.4f, 1.65f)
                close()
                moveToRelative(2.69f, 0.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.03f, 0f)
                lineTo(3.5f, 7.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.4f, 1.62f)
                lineToRelative(2.15f, 5.95f)
                curveToRelative(0.21f, 0.6f, 0.78f, 0.99f, 1.4f, 0.99f)
                horizontalLineToRelative(6.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.42f, -1.02f)
                lineToRelative(2.02f, -6.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.4f, -1.58f)
                lineToRelative(-5.43f, -4.99f)
                close()
            }
        }.build()
        return _Pentagon20!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon20: ImageVector? = null
