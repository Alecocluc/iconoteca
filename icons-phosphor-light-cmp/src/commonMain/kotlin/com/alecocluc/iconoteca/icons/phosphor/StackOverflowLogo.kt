package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.StackOverflowLogo: ImageVector
    get() {
        if (_StackOverflowLogo != null) {
            return _StackOverflowLogo!!
        }
        _StackOverflowLogo = ImageVector.Builder(
            name = "StackOverflowLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 152.09f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(152.09f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(210f)
                horizontalLineTo(202f)
                verticalLineTo(152.09f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-126f, 30f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                close()
                moveToRelative(5.4f, -52.93f)
                lineToRelative(77.27f, 20.67f)
                arcToRelative(6f, 6f, 0f, true, false, 3.11f, -11.57f)
                lineTo(96.5f, 117.54f)
                arcToRelative(6f, 6f, 0f, true, false, -3.1f, 11.58f)
                close()
                moveToRelative(18.93f, -49.74f)
                lineToRelative(69.28f, 40f)
                arcToRelative(6.05f, 6.05f, 0f, false, false, 3f, 0.8f)
                arcToRelative(6f, 6f, 0f, false, false, 3f, -11.18f)
                lineTo(118.33f, 69f)
                arcToRelative(6f, 6f, 0f, true, false, -6f, 10.38f)
                close()
                moveToRelative(87.75f, 13.35f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(152f, 27.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.47f)
                close()
            }
        }.build()
        return _StackOverflowLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StackOverflowLogo: ImageVector? = null
