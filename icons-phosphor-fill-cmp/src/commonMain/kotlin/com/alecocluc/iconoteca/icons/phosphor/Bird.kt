package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Bird: ImageVector
    get() {
        if (_Bird != null) {
            return _Bird!!
        }
        _Bird = ImageVector.Builder(
            name = "Bird",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.44f, 73.34f)
                lineTo(213.21f, 57.86f)
                arcTo(60f, 60f, 0f, false, false, 96f, 76f)
                verticalLineTo(93.19f)
                lineTo(1.75f, 211f)
                arcTo(8f, 8f, 0f, false, false, 8f, 224f)
                horizontalLineTo(112f)
                arcTo(104.11f, 104.11f, 0f, false, false, 216f, 120f)
                verticalLineTo(100.28f)
                lineToRelative(20.44f, -13.62f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(110.15f, 141.12f)
                lineToRelative(-40f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, -10.24f)
                lineToRelative(40f, -48f)
                arcToRelative(8f, 8f, 0f, true, true, 12.3f, 10.24f)
                close()
                moveTo(164f, 80f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 80f)
                close()
            }
        }.build()
        return _Bird!!
    }

@Suppress("ObjectPropertyName")
private var _Bird: ImageVector? = null
