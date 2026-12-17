package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Iot20: ImageVector
    get() {
        if (_Iot20 != null) {
            return _Iot20!!
        }
        _Iot20 = ImageVector.Builder(
            name = "Iot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, -2.65f, 1.89f)
                lineToRelative(-1.28f, 1.94f)
                arcTo(3f, 3f, 0f, false, true, 13f, 9.99f)
                lineToRelative(1.17f, 0.2f)
                arcToRelative(2f, 2f, 0f, true, true, -0.16f, 0.99f)
                lineToRelative(-1.17f, -0.2f)
                arcToRelative(3.01f, 3.01f, 0f, false, true, -1.43f, 1.67f)
                lineToRelative(0.45f, 1.36f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, true, true, -1.1f, 0.31f)
                lineToRelative(-0.44f, -1.35f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, -2.87f, -1.18f)
                lineToRelative(-1.64f, 0.78f)
                arcTo(2f, 2f, 0f, false, true, 4f, 15f)
                arcToRelative(2f, 2f, 0f, true, true, 1.5f, -3.32f)
                lineToRelative(1.64f, -0.79f)
                arcTo(3f, 3f, 0f, false, true, 7.77f, 8f)
                lineToRelative(-0.93f, -1.17f)
                arcToRelative(2f, 2f, 0f, true, true, 0.77f, -0.63f)
                lineToRelative(0.95f, 1.18f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 2.68f, -0.1f)
                lineToRelative(1.28f, -1.94f)
                arcTo(2f, 2f, 0f, true, true, 16f, 4f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveTo(6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(8f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(3f, -4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Iot20!!
    }

@Suppress("ObjectPropertyName")
private var _Iot20: ImageVector? = null
