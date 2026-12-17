package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Globe: ImageVector
    get() {
        if (_Globe != null) {
            return _Globe!!
        }
        _Globe = ImageVector.Builder(
            name = "Globe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(81.57f, 64f)
                horizontalLineTo(169.39f)
                arcToRelative(139.15f, 139.15f, 0f, false, false, -23.45f, -50.2f)
                arcTo(90.32f, 90.32f, 0f, false, true, 209.57f, 90f)
                close()
                moveTo(218f, 128f)
                arcToRelative(89.7f, 89.7f, 0f, false, true, -3.83f, 26f)
                horizontalLineTo(171.86f)
                arcToRelative(159f, 159f, 0f, false, false, 0f, -52f)
                horizontalLineToRelative(42.31f)
                arcTo(89.7f, 89.7f, 0f, false, true, 218f, 128f)
                close()
                moveToRelative(-90f, 90f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.32f, -0.59f)
                curveTo(113.8f, 203.54f, 104.34f, 185.73f, 99f, 166f)
                horizontalLineToRelative(58f)
                curveToRelative(-5.34f, 19.73f, -14.8f, 37.54f, -27.68f, 51.41f)
                arcTo(1.75f, 1.75f, 0f, false, true, 128f, 218f)
                close()
                moveTo(96.31f, 154f)
                arcToRelative(147.48f, 147.48f, 0f, false, true, 0f, -52f)
                horizontalLineToRelative(63.38f)
                arcToRelative(147.48f, 147.48f, 0f, false, true, 0f, 52f)
                close()
                moveTo(38f, 128f)
                arcToRelative(89.7f, 89.7f, 0f, false, true, 3.83f, -26f)
                horizontalLineTo(84.14f)
                arcToRelative(159f, 159f, 0f, false, false, 0f, 52f)
                horizontalLineTo(41.83f)
                arcTo(89.7f, 89.7f, 0f, false, true, 38f, 128f)
                close()
                moveToRelative(90f, -90f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 1.32f, 0.59f)
                curveTo(142.2f, 52.46f, 151.66f, 70.27f, 157f, 90f)
                horizontalLineTo(99f)
                curveToRelative(5.34f, -19.73f, 14.8f, -37.54f, 27.68f, -51.41f)
                arcTo(1.75f, 1.75f, 0f, false, true, 128f, 38f)
                close()
                moveToRelative(-17.94f, 1.8f)
                arcTo(139.15f, 139.15f, 0f, false, false, 86.61f, 90f)
                horizontalLineTo(46.43f)
                arcTo(90.32f, 90.32f, 0f, false, true, 110.06f, 39.8f)
                close()
                moveTo(46.43f, 166f)
                horizontalLineTo(86.61f)
                arcToRelative(139.15f, 139.15f, 0f, false, false, 23.45f, 50.2f)
                arcTo(90.32f, 90.32f, 0f, false, true, 46.43f, 166f)
                close()
                moveToRelative(99.51f, 50.2f)
                arcTo(139.15f, 139.15f, 0f, false, false, 169.39f, 166f)
                horizontalLineToRelative(40.18f)
                arcTo(90.32f, 90.32f, 0f, false, true, 145.94f, 216.2f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
