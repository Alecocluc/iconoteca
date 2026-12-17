package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(92.8f, 145.6f)
                arcToRelative(8f, 8f, 0f, true, true, -9.6f, 12.8f)
                lineToRelative(-32f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -12.8f)
                lineToRelative(32f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 9.6f, 12.8f)
                lineTo(69.33f, 128f)
                close()
                moveToRelative(58.89f, -71.4f)
                lineToRelative(-32f, 112f)
                arcToRelative(8f, 8f, 0f, true, true, -15.38f, -4.4f)
                lineToRelative(32f, -112f)
                arcToRelative(8f, 8f, 0f, false, true, 15.38f, 4.4f)
                close()
                moveToRelative(53.11f, 60.2f)
                lineToRelative(-32f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -9.6f, -12.8f)
                lineTo(186.67f, 128f)
                lineTo(163.2f, 110.4f)
                arcToRelative(8f, 8f, 0f, true, true, 9.6f, -12.8f)
                lineToRelative(32f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 12.8f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
