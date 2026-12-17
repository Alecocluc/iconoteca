package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ReadAloud32: ImageVector
    get() {
        if (_ReadAloud32 != null) {
            return _ReadAloud32!!
        }
        _ReadAloud32 = ImageVector.Builder(
            name = "ReadAloud32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.65f, 3.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.27f)
                arcToRelative(14f, 14f, 0f, false, true, 8.61f, 14.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, -0.1f)
                arcToRelative(13f, 13f, 0f, false, false, -8f, -13.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.27f, -0.66f)
                close()
                moveToRelative(-6.21f, 1.34f)
                arcToRelative(1f, 1f, 0f, false, false, -1.88f, 0f)
                lineTo(3.03f, 27.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.94f, 0.35f)
                lineTo(6.86f, 20f)
                horizontalLineToRelative(11.29f)
                lineToRelative(2.88f, 7.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, -0.35f)
                lineTo(13.44f, 4.65f)
                close()
                moveTo(17.77f, 19f)
                horizontalLineTo(7.23f)
                lineTo(12.5f, 5f)
                lineToRelative(5.27f, 14f)
                close()
                moveToRelative(1.97f, -11.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0.87f)
                arcTo(9f, 9f, 0f, false, true, 24f, 15.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.06f)
                arcToRelative(9.99f, 9.99f, 0f, false, false, -5.25f, -8.28f)
                close()
            }
        }.build()
        return _ReadAloud32!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud32: ImageVector? = null
