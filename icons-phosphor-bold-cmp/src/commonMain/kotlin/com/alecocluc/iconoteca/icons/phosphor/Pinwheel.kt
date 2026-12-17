package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pinwheel: ImageVector
    get() {
        if (_Pinwheel != null) {
            return _Pinwheel!!
        }
        _Pinwheel = ImageVector.Builder(
            name = "Pinwheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 215.52f)
                lineToRelative(-44f, -44f)
                arcToRelative(64f, 64f, 0f, false, false, 35.59f, -81f)
                arcToRelative(12f, 12f, 0f, false, false, -15.38f, -7.17f)
                lineToRelative(-35.61f, 13f)
                arcTo(64f, 64f, 0f, false, false, 90.59f, 15.89f)
                arcToRelative(12f, 12f, 0f, false, false, -7.17f, 15.38f)
                lineToRelative(13f, 35.61f)
                arcToRelative(64f, 64f, 0f, false, false, -80.49f, 82.55f)
                arcToRelative(12f, 12f, 0f, false, false, 15.38f, 7.17f)
                lineToRelative(35.61f, -13f)
                arcToRelative(63.94f, 63.94f, 0f, false, false, 82.55f, 80.49f)
                arcToRelative(12f, 12f, 0f, false, false, 7.17f, -15.38f)
                lineToRelative(-12.95f, -35.59f)
                arcToRelative(63.53f, 63.53f, 0f, false, false, 15.7f, 3.16f)
                lineToRelative(56.17f, 56.17f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(129.38f, 39.78f)
                arcToRelative(40f, 40f, 0f, false, true, 7.43f, 68f)
                lineTo(110.7f, 36.05f)
                arcTo(39.81f, 39.81f, 0f, false, true, 129.38f, 39.78f)
                close()
                moveTo(36.05f, 129.32f)
                arcToRelative(40f, 40f, 0f, false, true, 71.75f, -26.11f)
                close()
                moveToRelative(74.59f, 70.92f)
                arcToRelative(40f, 40f, 0f, false, true, -7.43f, -68f)
                lineTo(129.32f, 204f)
                arcTo(39.83f, 39.83f, 0f, false, true, 110.64f, 200.24f)
                close()
                moveToRelative(36.45f, -51.51f)
                arcToRelative(39.86f, 39.86f, 0f, false, true, -14.87f, -11.92f)
                lineTo(204f, 110.7f)
                arcToRelative(40f, 40f, 0f, false, true, -56.88f, 38f)
                close()
            }
        }.build()
        return _Pinwheel!!
    }

@Suppress("ObjectPropertyName")
private var _Pinwheel: ImageVector? = null
