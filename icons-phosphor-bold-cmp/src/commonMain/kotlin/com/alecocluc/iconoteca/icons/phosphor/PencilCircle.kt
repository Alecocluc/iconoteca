package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PencilCircle: ImageVector
    get() {
        if (_PencilCircle != null) {
            return _PencilCircle!!
        }
        _PencilCircle = ImageVector.Builder(
            name = "PencilCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.37f, 51.6f)
                arcTo(108.08f, 108.08f, 0f, true, false, 236f, 128f)
                arcTo(108.09f, 108.09f, 0f, false, false, 204.37f, 51.6f)
                close()
                moveTo(92f, 200f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(11.11f)
                arcToRelative(83.78f, 83.78f, 0f, false, true, -24f, -7.22f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(3.89f)
                arcToRelative(83.78f, 83.78f, 0f, false, true, -24f, 7.22f)
                close()
                moveToRelative(-33.86f, -52f)
                horizontalLineToRelative(43.72f)
                lineToRelative(7.57f, 16.42f)
                arcTo(35.95f, 35.95f, 0f, false, false, 128f, 173.22f)
                arcToRelative(35.95f, 35.95f, 0f, false, false, -29.43f, -8.79f)
                close()
                moveToRelative(11.08f, -24f)
                lineTo(128f, 100.62f)
                lineTo(138.78f, 124f)
                close()
                moveTo(188f, 186.79f)
                verticalLineTo(176f)
                arcToRelative(12.15f, 12.15f, 0f, false, false, -1.1f, -5f)
                lineToRelative(-48f, -104f)
                arcToRelative(12f, 12f, 0f, false, false, -21.8f, 0f)
                lineTo(69.1f, 171f)
                arcToRelative(12.15f, 12.15f, 0f, false, false, -1.1f, 5f)
                verticalLineToRelative(10.77f)
                arcToRelative(84f, 84f, 0f, true, true, 120f, 0f)
                close()
            }
        }.build()
        return _PencilCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PencilCircle: ImageVector? = null
