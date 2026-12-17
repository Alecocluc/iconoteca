package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bicycle: ImageVector
    get() {
        if (_Bicycle != null) {
            return _Bicycle!!
        }
        _Bicycle = ImageVector.Builder(
            name = "Bicycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 108f)
                arcToRelative(51.82f, 51.82f, 0f, false, false, -15.13f, 2.25f)
                lineTo(168.89f, 76f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, false, -10.37f, 18f)
                lineToRelative(8.14f, 14f)
                horizontalLineTo(109.56f)
                lineTo(94.37f, 58f)
                arcTo(12f, 12f, 0f, false, false, 84f, 52f)
                horizontalLineTo(52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(77.11f)
                lineTo(88.18f, 95f)
                lineTo(74f, 112.89f)
                arcToRelative(52.17f, 52.17f, 0f, true, false, 18.8f, 14.92f)
                lineToRelative(8.37f, -10.57f)
                lineTo(118f, 146.05f)
                arcTo(12f, 12f, 0f, true, false, 138.7f, 134f)
                lineTo(123.56f, 108f)
                horizontalLineToRelative(36.21f)
                lineToRelative(8.39f, 14.38f)
                arcTo(52f, 52f, 0f, true, false, 204f, 108f)
                close()
                moveTo(80f, 160f)
                arcToRelative(28f, 28f, 0f, true, true, -21.71f, -27.28f)
                lineToRelative(-15.7f, 19.83f)
                arcToRelative(12f, 12f, 0f, false, false, 18.82f, 14.9f)
                lineToRelative(15.7f, -19.83f)
                arcTo(27.84f, 27.84f, 0f, false, true, 80f, 160f)
                close()
                moveToRelative(124f, 28f)
                arcToRelative(28f, 28f, 0f, false, true, -23.11f, -43.79f)
                lineToRelative(12.74f, 21.84f)
                arcTo(12f, 12f, 0f, false, false, 214.37f, 154f)
                lineToRelative(-12.75f, -21.84f)
                curveToRelative(0.79f, -0.07f, 1.58f, -0.11f, 2.38f, -0.11f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                close()
            }
        }.build()
        return _Bicycle!!
    }

@Suppress("ObjectPropertyName")
private var _Bicycle: ImageVector? = null
