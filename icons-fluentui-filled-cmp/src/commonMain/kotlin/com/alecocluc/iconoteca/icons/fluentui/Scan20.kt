package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Scan20: ImageVector
    get() {
        if (_Scan20 != null) {
            return _Scan20!!
        }
        _Scan20 = ImageVector.Builder(
            name = "Scan20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.7f, 3.5f)
                lineTo(7.02f, 8.19f)
                lineToRelative(-0.18f, 0.33f)
                lineToRelative(-1.65f, -2.87f)
                arcTo(6.48f, 6.48f, 0f, false, true, 9.7f, 3.51f)
                close()
                moveTo(8.28f, 9f)
                lineToRelative(0.03f, -0.05f)
                arcToRelative(2f, 2f, 0f, false, true, 3.43f, 0.05f)
                lineToRelative(0.03f, 0.06f)
                arcToRelative(2f, 2f, 0f, false, true, -0.03f, 1.94f)
                lineToRelative(-0.03f, 0.05f)
                arcTo(2f, 2f, 0f, false, true, 8.27f, 11f)
                lineToRelative(-0.03f, -0.06f)
                arcTo(2f, 2f, 0f, false, true, 8.27f, 9f)
                close()
                moveToRelative(-1.35f, 2.67f)
                lineToRelative(0.2f, 0.33f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0.41f, -5f)
                lineToRelative(2.7f, 4.67f)
                close()
                moveTo(10f, 13.5f)
                lineToRelative(0.3f, -0.01f)
                lineToRelative(-1.66f, 2.87f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -4.12f, -2.86f)
                horizontalLineTo(10f)
                close()
                moveToRelative(2.99f, -1.68f)
                lineToRelative(0.18f, -0.33f)
                lineToRelative(1.65f, 2.87f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -4.53f, 2.13f)
                lineToRelative(2.7f, -4.67f)
                close()
                moveToRelative(0.09f, -3.49f)
                arcToRelative(3.52f, 3.52f, 0f, false, false, -0.2f, -0.33f)
                horizontalLineToRelative(3.3f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.41f, 5f)
                lineToRelative(-2.7f, -4.67f)
                close()
                moveTo(10f, 6.5f)
                lineToRelative(-0.3f, 0.01f)
                lineToRelative(1.66f, -2.87f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 4.12f, 2.86f)
                horizontalLineTo(10f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _Scan20!!
    }

@Suppress("ObjectPropertyName")
private var _Scan20: ImageVector? = null
