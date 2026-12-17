package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudSlash: ImageVector
    get() {
        if (_CloudSlash != null) {
            return _CloudSlash!!
        }
        _CloudSlash = ImageVector.Builder(
            name = "CloudSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineToRelative(40.18f, 44.2f)
                curveToRelative(-0.45f, 0.87f, -0.9f, 1.75f, -1.32f, 2.64f)
                arcTo(62f, 62f, 0f, true, false, 72f, 214f)
                horizontalLineToRelative(88f)
                arcToRelative(85.23f, 85.23f, 0f, false, false, 32.35f, -6.3f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(160f, 202f)
                horizontalLineTo(72f)
                arcToRelative(50f, 50f, 0f, true, true, 5.9f, -99.64f)
                arcTo(86.25f, 86.25f, 0f, false, false, 74f, 128f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(73.92f, 73.92f, 0f, false, true, 6.44f, -30.2f)
                lineToRelative(91.22f, 100.34f)
                arcTo(73.65f, 73.65f, 0f, false, true, 160f, 202f)
                close()
                moveToRelative(86f, -74f)
                arcToRelative(85.85f, 85.85f, 0f, false, true, -21.85f, 57.27f)
                arcToRelative(6f, 6f, 0f, false, true, -4.47f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, -4.47f, -10f)
                arcToRelative(74f, 74f, 0f, false, false, -99f, -108.92f)
                arcToRelative(6f, 6f, 0f, true, true, -7.11f, -9.67f)
                arcTo(86f, 86f, 0f, false, true, 246f, 128f)
                close()
            }
        }.build()
        return _CloudSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSlash: ImageVector? = null
