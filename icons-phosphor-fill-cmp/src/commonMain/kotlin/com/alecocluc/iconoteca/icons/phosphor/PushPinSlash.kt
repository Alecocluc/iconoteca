package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PushPinSlash: ImageVector
    get() {
        if (_PushPinSlash != null) {
            return _PushPinSlash!!
        }
        _PushPinSlash = ImageVector.Builder(
            name = "PushPinSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.93f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineToRelative(-21.84f, -24f)
                arcToRelative(89.75f, 89.75f, 0f, false, true, -11.58f, 20.27f)
                arcTo(15.93f, 15.93f, 0f, false, true, 157f, 224f)
                curveToRelative(-0.38f, 0f, -0.75f, 0f, -1.13f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, -11.32f, -4.69f)
                lineTo(96.29f, 171f)
                lineTo(53.66f, 213.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(85f, 159.71f)
                lineToRelative(-48.3f, -48.3f)
                arcTo(16f, 16f, 0f, false, true, 38f, 87.63f)
                arcTo(69.82f, 69.82f, 0f, false, true, 67.37f, 73.2f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                lineTo(182.3f, 175.83f)
                lineToRelative(0f, 0f)
                close()
                moveTo(235.32f, 81.37f)
                lineTo(174.63f, 20.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(110.77f, 62.06f)
                arcToRelative(8f, 8f, 0f, false, false, -0.25f, 11f)
                lineToRelative(68.57f, 75.43f)
                arcToRelative(8f, 8f, 0f, false, false, 5.74f, 2.62f)
                horizontalLineTo(185f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.35f)
                lineTo(235.32f, 104f)
                arcTo(16f, 16f, 0f, false, false, 235.32f, 81.37f)
                close()
            }
        }.build()
        return _PushPinSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSlash: ImageVector? = null
