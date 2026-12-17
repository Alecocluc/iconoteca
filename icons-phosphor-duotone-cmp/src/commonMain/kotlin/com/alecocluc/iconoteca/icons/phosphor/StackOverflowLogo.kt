package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.StackOverflowLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 152f)
                verticalLineToRelative(64f)
                horizontalLineTo(48f)
                verticalLineTo(152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 152.09f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152.09f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(208f)
                horizontalLineTo(200f)
                verticalLineTo(152.09f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-128f, 32f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                close()
                moveToRelative(4.88f, -53f)
                lineToRelative(77.27f, 20.68f)
                arcToRelative(7.89f, 7.89f, 0f, false, false, 2.08f, 0.28f)
                arcToRelative(8f, 8f, 0f, false, false, 2.07f, -15.71f)
                lineTo(97f, 115.61f)
                arcTo(8f, 8f, 0f, true, false, 92.88f, 131f)
                close()
                moveToRelative(18.45f, -49.93f)
                lineToRelative(69.28f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 10.93f, -2.93f)
                arcToRelative(8f, 8f, 0f, false, false, -2.93f, -10.91f)
                lineTo(119.33f, 67.27f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 13.84f)
                close()
                moveToRelative(87.33f, 13f)
                arcTo(8f, 8f, 0f, true, false, 210f, 82.84f)
                lineToRelative(-56.57f, -56.5f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.3f)
                close()
            }
        }.build()
        return _StackOverflowLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StackOverflowLogo: ImageVector? = null
