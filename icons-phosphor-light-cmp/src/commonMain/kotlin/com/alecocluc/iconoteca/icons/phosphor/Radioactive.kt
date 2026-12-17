package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Radioactive: ImageVector
    get() {
        if (_Radioactive != null) {
            return _Radioactive!!
        }
        _Radioactive = ImageVector.Builder(
            name = "Radioactive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 134f)
                horizontalLineTo(40f)
                arcToRelative(13.94f, 13.94f, 0f, false, true, -10.28f, -4.56f)
                arcToRelative(14.17f, 14.17f, 0f, false, true, -3.66f, -10.84f)
                arcToRelative(101.81f, 101.81f, 0f, false, true, 42.75f, -74f)
                arcTo(14f, 14f, 0f, false, true, 89f, 49f)
                lineToRelative(26f, 45f)
                arcToRelative(6f, 6f, 0f, false, true, -10.4f, 6f)
                lineTo(78.62f, 55f)
                arcToRelative(2f, 2f, 0f, false, false, -2.88f, -0.65f)
                arcTo(89.83f, 89.83f, 0f, false, false, 38f, 119.68f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, 0.57f, 1.67f)
                arcTo(1.88f, 1.88f, 0f, false, false, 40f, 122f)
                horizontalLineTo(92f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(137.94f, -15.4f)
                arcToRelative(101.81f, 101.81f, 0f, false, false, -42.75f, -74f)
                arcTo(14f, 14f, 0f, false, false, 167f, 49f)
                lineTo(141f, 94f)
                arcToRelative(6f, 6f, 0f, false, false, 10.4f, 6f)
                lineTo(177.38f, 55f)
                arcToRelative(2f, 2f, 0f, false, true, 2.88f, -0.65f)
                arcTo(89.83f, 89.83f, 0f, false, true, 218f, 119.68f)
                arcToRelative(2.13f, 2.13f, 0f, false, true, -0.57f, 1.67f)
                arcTo(1.88f, 1.88f, 0f, false, true, 216f, 122f)
                horizontalLineTo(164f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(52f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 10.28f, -4.56f)
                arcTo(14.17f, 14.17f, 0f, false, false, 229.94f, 118.6f)
                close()
                moveTo(151.2f, 156.18f)
                arcToRelative(6f, 6f, 0f, true, false, -10.39f, 6f)
                lineToRelative(25.82f, 44.73f)
                arcToRelative(2f, 2f, 0f, false, true, -0.88f, 2.82f)
                arcToRelative(90.29f, 90.29f, 0f, false, true, -75.5f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -0.88f, -2.82f)
                lineToRelative(25.82f, -44.73f)
                arcToRelative(6f, 6f, 0f, true, false, -10.39f, -6f)
                lineTo(79f, 200.91f)
                arcToRelative(14f, 14f, 0f, false, false, 6.23f, 19.71f)
                arcToRelative(102.29f, 102.29f, 0f, false, false, 85.58f, 0f)
                arcTo(14f, 14f, 0f, false, false, 177f, 200.91f)
                close()
                moveTo(128f, 138f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 138f)
                close()
            }
        }.build()
        return _Radioactive!!
    }

@Suppress("ObjectPropertyName")
private var _Radioactive: ImageVector? = null
