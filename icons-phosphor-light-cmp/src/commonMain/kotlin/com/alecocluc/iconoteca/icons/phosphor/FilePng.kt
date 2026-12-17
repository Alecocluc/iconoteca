package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FilePng: ImageVector
    get() {
        if (_FilePng != null) {
            return _FilePng!!
        }
        _FilePng = ImageVector.Builder(
            name = "FilePng",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 146f)
                horizontalLineTo(44f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineTo(60f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, -52f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(50f)
                verticalLineTo(158f)
                horizontalLineTo(60f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                close()
                moveToRelative(162f, 14.87f)
                arcToRelative(6f, 6f, 0f, false, true, -1.67f, 4.15f)
                arcTo(28.06f, 28.06f, 0f, false, true, 200f, 214f)
                curveToRelative(-16.54f, 0f, -30f, -15.25f, -30f, -34f)
                reflectiveCurveToRelative(13.46f, -34f, 30f, -34f)
                arcToRelative(27.43f, 27.43f, 0f, false, true, 15.36f, 4.77f)
                arcToRelative(6f, 6f, 0f, false, true, -6.72f, 9.95f)
                arcTo(15.25f, 15.25f, 0f, false, false, 200f, 158f)
                curveToRelative(-9.93f, 0f, -18f, 9.87f, -18f, 22f)
                reflectiveCurveToRelative(8.07f, 22f, 18f, 22f)
                arcToRelative(15.75f, 15.75f, 0f, false, false, 10f, -3.73f)
                verticalLineTo(190f)
                horizontalLineToRelative(-2f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                close()
                moveTo(154f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -4.17f, 5.71f)
                arcTo(5.78f, 5.78f, 0f, false, true, 148f, 214f)
                arcToRelative(6f, 6f, 0f, false, true, -4.88f, -2.51f)
                lineTo(114f, 170.72f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 10.88f, -3.49f)
                lineTo(142f, 189.28f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(48f, 118f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -1.76f, -4.24f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(72f)
                arcTo(6f, 6f, 0f, false, false, 48f, 118f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
            }
        }.build()
        return _FilePng!!
    }

@Suppress("ObjectPropertyName")
private var _FilePng: ImageVector? = null
