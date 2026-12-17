package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PushPinSimpleSlash: ImageVector
    get() {
        if (_PushPinSimpleSlash != null) {
            return _PushPinSimpleSlash!!
        }
        _PushPinSimpleSlash = ImageVector.Builder(
            name = "PushPinSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(87.25f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(180.77f)
                lineToRelative(19.58f, 111f)
                arcToRelative(4f, 4f, 0f, false, true, -3.24f, 4.63f)
                arcToRelative(3.33f, 3.33f, 0f, false, true, -0.7f, 0.07f)
                arcToRelative(4f, 4f, 0f, false, true, -3.93f, -3.31f)
                lineTo(172.64f, 44f)
                horizontalLineTo(91.25f)
                arcTo(4f, 4f, 0f, false, true, 87.25f, 40f)
                close()
                moveTo(210.69f, 219f)
                arcToRelative(4f, 4f, 0f, false, true, -5.65f, -0.27f)
                lineTo(169.87f, 180f)
                horizontalLineTo(132f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(52.64f)
                lineTo(70.52f, 70.72f)
                lineTo(45f, 42.69f)
                arcTo(4f, 4f, 0f, false, true, 51f, 37.31f)
                lineToRelative(160f, 176f)
                arcTo(4f, 4f, 0f, false, true, 210.69f, 219f)
                close()
                moveToRelative(-48.1f, -47f)
                lineTo(77.32f, 78.2f)
                lineTo(60.77f, 172f)
                close()
            }
        }.build()
        return _PushPinSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimpleSlash: ImageVector? = null
