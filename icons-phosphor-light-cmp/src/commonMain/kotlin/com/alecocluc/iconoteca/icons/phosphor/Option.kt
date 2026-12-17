package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Option: ImageVector
    get() {
        if (_Option != null) {
            return _Option!!
        }
        _Option = ImageVector.Builder(
            name = "Option",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 184f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160.94f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, -12.52f, -7.74f)
                lineTo(96.84f, 79.11f)
                arcTo(2f, 2f, 0f, false, false, 95.06f, 78f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(95.06f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, 12.52f, 7.74f)
                lineToRelative(51.58f, 103.15f)
                arcToRelative(2f, 2f, 0f, false, false, 1.78f, 1.11f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 184f)
                close()
                moveTo(152f, 78f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
        }.build()
        return _Option!!
    }

@Suppress("ObjectPropertyName")
private var _Option: ImageVector? = null
