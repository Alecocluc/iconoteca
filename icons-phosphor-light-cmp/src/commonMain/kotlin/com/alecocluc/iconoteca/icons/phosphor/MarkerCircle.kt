package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MarkerCircle: ImageVector
    get() {
        if (_MarkerCircle != null) {
            return _MarkerCircle!!
        }
        _MarkerCircle = ImageVector.Builder(
            name = "MarkerCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.12f, 55.87f)
                arcTo(102f, 102f, 0f, true, false, 55.88f, 200.12f)
                arcTo(102f, 102f, 0f, true, false, 200.12f, 55.87f)
                close()
                moveTo(86f, 207.64f)
                verticalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(31.64f)
                arcToRelative(90.32f, 90.32f, 0f, false, true, -84f, 0f)
                close()
                moveTo(104f, 142f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                horizontalLineTo(102f)
                verticalLineTo(144f)
                arcTo(2f, 2f, 0f, false, true, 104f, 142f)
                close()
                moveToRelative(11.54f, -12f)
                lineTo(126f, 79.59f)
                arcToRelative(2f, 2f, 0f, false, true, 3.92f, 0f)
                lineTo(140.46f, 130f)
                close()
                moveToRelative(76.1f, 61.64f)
                arcTo(92.76f, 92.76f, 0f, false, true, 182f, 200f)
                verticalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineToRelative(-2f)
                verticalLineTo(144f)
                arcToRelative(14f, 14f, 0f, false, false, -13.27f, -14f)
                lineToRelative(-11f, -52.9f)
                arcToRelative(14f, 14f, 0f, false, false, -27.42f, 0f)
                lineToRelative(-11f, 52.9f)
                arcTo(14f, 14f, 0f, false, false, 90f, 144f)
                verticalLineToRelative(18f)
                horizontalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(24f)
                arcToRelative(92.76f, 92.76f, 0f, false, true, -9.64f, -8.37f)
                arcToRelative(90f, 90f, 0f, true, true, 127.28f, 0f)
                close()
            }
        }.build()
        return _MarkerCircle!!
    }

@Suppress("ObjectPropertyName")
private var _MarkerCircle: ImageVector? = null
