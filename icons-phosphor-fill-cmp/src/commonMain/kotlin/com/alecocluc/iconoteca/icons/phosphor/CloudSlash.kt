package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CloudSlash: ImageVector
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
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(81.32f, 88.55f)
                lineToRelative(-0.06f, 0.12f)
                arcTo(64f, 64f, 0f, true, false, 72f, 216f)
                horizontalLineToRelative(88f)
                arcToRelative(87.34f, 87.34f, 0f, false, false, 31.8f, -5.93f)
                lineToRelative(10.28f, 11.31f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 40f)
                arcToRelative(87.35f, 87.35f, 0f, false, false, -52.11f, 17.08f)
                arcToRelative(8f, 8f, 0f, false, false, -1.18f, 11.83f)
                lineTo(213.76f, 186.66f)
                arcToRelative(8f, 8f, 0f, false, false, 5.92f, 2.62f)
                horizontalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, false, 5.94f, -2.67f)
                arcTo(88f, 88f, 0f, false, false, 160f, 40f)
                close()
            }
        }.build()
        return _CloudSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSlash: ImageVector? = null
