package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleFour: ImageVector
    get() {
        if (_NumberCircleFour != null) {
            return _NumberCircleFour!!
        }
        _NumberCircleFour = ImageVector.Builder(
            name = "NumberCircleFour",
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
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(38f, -74f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(150f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(150f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -5.69f, -7.9f)
                lineToRelative(24f, -72f)
                arcToRelative(6f, 6f, 0f, true, true, 11.38f, 3.8f)
                lineTo(104.32f, 138f)
                horizontalLineTo(138f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(10f)
                arcTo(6f, 6f, 0f, false, true, 166f, 144f)
                close()
            }
        }.build()
        return _NumberCircleFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFour: ImageVector? = null
