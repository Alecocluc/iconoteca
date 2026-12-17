package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 224f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 148f, 224f)
                close()
                moveTo(128f, 108f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 108f)
                close()
                moveToRelative(91.72f, 47f)
                lineTo(207.35f, 210.6f)
                arcToRelative(11.9f, 11.9f, 0f, false, true, -7.72f, 8.71f)
                arcToRelative(12.17f, 12.17f, 0f, false, true, -4f, 0.69f)
                arcToRelative(11.94f, 11.94f, 0f, false, true, -7.43f, -2.6f)
                lineTo(159.85f, 196f)
                horizontalLineTo(96.15f)
                lineTo(67.81f, 217.4f)
                arcToRelative(11.94f, 11.94f, 0f, false, true, -7.43f, 2.6f)
                arcToRelative(12.17f, 12.17f, 0f, false, true, -4f, -0.69f)
                arcToRelative(11.9f, 11.9f, 0f, false, true, -7.72f, -8.71f)
                lineTo(36.28f, 155f)
                arcToRelative(12f, 12f, 0f, false, true, 2.5f, -10.28f)
                lineToRelative(29.35f, -35.23f)
                curveToRelative(3.3f, -53.33f, 41.83f, -86.68f, 52.52f, -94.94f)
                arcToRelative(12f, 12f, 0f, false, true, 14.7f, 0f)
                curveToRelative(10.69f, 8.26f, 49.22f, 41.61f, 52.52f, 94.94f)
                lineToRelative(29.35f, 35.23f)
                arcTo(12f, 12f, 0f, false, true, 219.72f, 155f)
                close()
                moveTo(97.11f, 188f)
                horizontalLineToRelative(61.78f)
                curveTo(214.07f, 92.49f, 145f, 32.05f, 130.46f, 20.84f)
                arcToRelative(4f, 4f, 0f, false, false, -4.92f, 0f)
                curveTo(111f, 32.05f, 41.93f, 92.49f, 97.11f, 188f)
                close()
                moveToRelative(-7.52f, 2.93f)
                curveTo(75.12f, 165.56f, 68.93f, 142.52f, 68f, 122.06f)
                lineTo(44.92f, 149.8f)
                arcToRelative(4f, 4f, 0f, false, false, -0.83f, 3.43f)
                lineToRelative(12.36f, 55.63f)
                arcToRelative(4f, 4f, 0f, false, false, 6.41f, 2.26f)
                lineToRelative(0.09f, -0.07f)
                close()
                moveTo(211.08f, 149.8f)
                lineTo(188f, 122.06f)
                curveToRelative(-0.89f, 20.46f, -7.08f, 43.5f, -21.55f, 68.87f)
                lineToRelative(26.64f, 20.12f)
                lineToRelative(0.09f, 0.07f)
                arcToRelative(4f, 4f, 0f, false, false, 6.41f, -2.26f)
                lineToRelative(12.36f, -55.63f)
                arcTo(4f, 4f, 0f, false, false, 211.08f, 149.8f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
