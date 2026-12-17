package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.StarAndCrescent: ImageVector
    get() {
        if (_StarAndCrescent != null) {
            return _StarAndCrescent!!
        }
        _StarAndCrescent = ImageVector.Builder(
            name = "StarAndCrescent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 206.4f)
                arcToRelative(8f, 8f, 0f, false, true, -4.36f, 7.13f)
                arcTo(94.93f, 94.93f, 0f, false, true, 112f, 224f)
                arcToRelative(96f, 96f, 0f, false, true, 0f, -192f)
                arcToRelative(94.93f, 94.93f, 0f, false, true, 43.64f, 10.47f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 14.25f)
                arcToRelative(80f, 80f, 0f, false, false, 0f, 142.56f)
                arcTo(8f, 8f, 0f, false, true, 160f, 206.4f)
                close()
                moveToRelative(91.17f, -85.75f)
                lineToRelative(-26.5f, -11.43f)
                lineToRelative(-2.31f, -29.84f)
                arcToRelative(8f, 8f, 0f, false, false, -14.14f, -4.47f)
                lineTo(189.63f, 97.42f)
                lineToRelative(-27.71f, -6.85f)
                arcToRelative(8f, 8f, 0f, false, false, -8.81f, 11.82f)
                lineTo(168.18f, 128f)
                lineToRelative(-15.07f, 25.61f)
                arcToRelative(8f, 8f, 0f, false, false, 8.81f, 11.82f)
                lineToRelative(27.71f, -6.85f)
                lineToRelative(18.59f, 22.51f)
                arcToRelative(8f, 8f, 0f, false, false, 14.14f, -4.47f)
                lineToRelative(2.31f, -29.84f)
                lineToRelative(26.5f, -11.43f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -14.7f)
                close()
            }
        }.build()
        return _StarAndCrescent!!
    }

@Suppress("ObjectPropertyName")
private var _StarAndCrescent: ImageVector? = null
