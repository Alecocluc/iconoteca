package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.IotAlert20: ImageVector
    get() {
        if (_IotAlert20 != null) {
            return _IotAlert20!!
        }
        _IotAlert20 = ImageVector.Builder(
            name = "IotAlert20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, -2.65f, 1.88f)
                lineToRelative(-1.28f, 1.95f)
                lineToRelative(0.3f, 0.33f)
                curveToRelative(-0.34f, 0.1f, -0.66f, 0.24f, -0.96f, 0.43f)
                arcTo(2f, 2f, 0f, false, false, 8f, 10f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, 1.94f)
                verticalLineToRelative(1.02f)
                arcToRelative(3f, 3f, 0f, false, true, -1.91f, -1.17f)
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
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(5.5f, -1f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.88f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(10.5f, 14f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
            }
        }.build()
        return _IotAlert20!!
    }

@Suppress("ObjectPropertyName")
private var _IotAlert20: ImageVector? = null
