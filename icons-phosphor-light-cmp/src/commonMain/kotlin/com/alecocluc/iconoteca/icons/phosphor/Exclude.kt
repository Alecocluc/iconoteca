package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Exclude: ImageVector
    get() {
        if (_Exclude != null) {
            return _Exclude!!
        }
        _Exclude = ImageVector.Builder(
            name = "Exclude",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.91f, 83.09f)
                arcToRelative(78f, 78f, 0f, true, false, -89.82f, 89.82f)
                arcToRelative(78f, 78f, 0f, true, false, 89.82f, -89.82f)
                close()
                moveTo(226f, 160f)
                arcToRelative(65.31f, 65.31f, 0f, false, true, -0.62f, 8.9f)
                lineToRelative(-53.76f, -53.77f)
                arcTo(77.84f, 77.84f, 0f, false, false, 174f, 96f)
                curveToRelative(0f, -0.17f, 0f, -0.33f, 0f, -0.49f)
                arcTo(66.1f, 66.1f, 0f, false, true, 226f, 160f)
                close()
                moveTo(45.31f, 53.79f)
                lineToRelative(55.5f, 55.5f)
                arcToRelative(77.86f, 77.86f, 0f, false, false, -12f, 19f)
                lineTo(34f, 73.48f)
                arcTo(66f, 66f, 0f, false, true, 45.31f, 53.79f)
                close()
                moveTo(73.48f, 34f)
                lineToRelative(54.8f, 54.81f)
                arcToRelative(77.86f, 77.86f, 0f, false, false, -19f, 12f)
                lineToRelative(-55.5f, -55.5f)
                arcTo(66f, 66f, 0f, false, true, 73.48f, 34f)
                close()
                moveTo(94f, 160f)
                arcToRelative(66.08f, 66.08f, 0f, false, true, 66f, -66f)
                curveToRelative(0.65f, 0f, 1.3f, 0f, 1.95f, 0f)
                curveToRelative(0f, 0.65f, 0.05f, 1.3f, 0.05f, 2f)
                arcToRelative(66.08f, 66.08f, 0f, false, true, -66f, 66f)
                curveToRelative(-0.65f, 0f, -1.3f, 0f, -2f, -0.05f)
                curveTo(94f, 161.3f, 94f, 160.65f, 94f, 160f)
                close()
                moveToRelative(52.71f, -4.81f)
                lineToRelative(55.5f, 55.5f)
                arcTo(66f, 66f, 0f, false, true, 182.52f, 222f)
                lineToRelative(-54.8f, -54.81f)
                arcTo(77.86f, 77.86f, 0f, false, false, 146.71f, 155.19f)
                close()
                moveToRelative(8.48f, -8.48f)
                arcToRelative(77.86f, 77.86f, 0f, false, false, 12f, -19f)
                lineTo(222f, 182.52f)
                arcToRelative(66f, 66f, 0f, false, true, -11.35f, 19.69f)
                close()
                moveToRelative(5.3f, -64.7f)
                horizontalLineTo(160f)
                arcToRelative(77.84f, 77.84f, 0f, false, false, -19.13f, 2.38f)
                lineTo(87.1f, 30.62f)
                arcTo(65.31f, 65.31f, 0f, false, true, 96f, 30f)
                arcTo(66.1f, 66.1f, 0f, false, true, 160.49f, 82f)
                close()
                moveTo(30f, 96f)
                arcToRelative(65.31f, 65.31f, 0f, false, true, 0.62f, -8.9f)
                lineToRelative(53.76f, 53.77f)
                arcTo(77.84f, 77.84f, 0f, false, false, 82f, 160f)
                curveToRelative(0f, 0.17f, 0f, 0.33f, 0f, 0.49f)
                arcTo(66.1f, 66.1f, 0f, false, true, 30f, 96f)
                close()
                moveToRelative(65.51f, 78f)
                horizontalLineTo(96f)
                arcToRelative(77.84f, 77.84f, 0f, false, false, 19.13f, -2.38f)
                lineToRelative(53.77f, 53.76f)
                arcToRelative(65.31f, 65.31f, 0f, false, true, -8.9f, 0.62f)
                arcTo(66.1f, 66.1f, 0f, false, true, 95.51f, 174f)
                close()
            }
        }.build()
        return _Exclude!!
    }

@Suppress("ObjectPropertyName")
private var _Exclude: ImageVector? = null
