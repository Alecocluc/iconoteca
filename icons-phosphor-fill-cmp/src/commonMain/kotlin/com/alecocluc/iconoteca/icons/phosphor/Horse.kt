package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Horse: ImageVector
    get() {
        if (_Horse != null) {
            return _Horse!!
        }
        _Horse = ImageVector.Builder(
            name = "Horse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.05f, 55f)
                arcTo(103.24f, 103.24f, 0f, false, false, 128f, 24f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(59.53f)
                lineTo(11.81f, 121.19f)
                arcToRelative(8f, 8f, 0f, false, false, -2.59f, 11.05f)
                lineToRelative(13.78f, 22f)
                lineToRelative(0.3f, 0.43f)
                arcToRelative(31.84f, 31.84f, 0f, false, false, 31.34f, 12.83f)
                curveToRelative(13.93f, -2.36f, 38.62f, -6.54f, 61.4f, 3.29f)
                lineToRelative(-26.6f, 36.57f)
                arcTo(84.71f, 84.71f, 0f, false, true, 69.34f, 194f)
                arcTo(8f, 8f, 0f, true, false, 58.67f, 206f)
                arcToRelative(103.32f, 103.32f, 0f, false, false, 69.26f, 26f)
                lineToRelative(2.17f, 0f)
                arcToRelative(104f, 104f, 0f, false, false, 72f, -177f)
                close()
                moveTo(124f, 112f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 124f, 112f)
                close()
            }
        }.build()
        return _Horse!!
    }

@Suppress("ObjectPropertyName")
private var _Horse: ImageVector? = null
