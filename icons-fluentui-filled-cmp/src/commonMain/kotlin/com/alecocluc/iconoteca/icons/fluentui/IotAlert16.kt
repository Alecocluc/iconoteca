package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.IotAlert16: ImageVector
    get() {
        if (_IotAlert16 != null) {
            return _IotAlert16!!
        }
        _IotAlert16 = ImageVector.Builder(
            name = "IotAlert16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.75f, 1.48f)
                lineTo(9.63f, 6.1f)
                lineToRelative(0.24f, 0.24f)
                arcTo(4f, 4f, 0f, false, false, 7.5f, 10f)
                verticalLineToRelative(0.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.4f, -0.82f)
                lineToRelative(-1.12f, 0.62f)
                lineToRelative(0.02f, 0.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -0.5f, -1.12f)
                lineToRelative(1.12f, -0.63f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.3f, -2.13f)
                lineToRelative(-0.77f, -0.77f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.77f, 0.76f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 2.13f, -0.3f)
                lineToRelative(0.63f, -1.12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.62f, -1f)
                close()
                moveTo(8.5f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.88f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(8.5f, 12f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
            }
        }.build()
        return _IotAlert16!!
    }

@Suppress("ObjectPropertyName")
private var _IotAlert16: ImageVector? = null
