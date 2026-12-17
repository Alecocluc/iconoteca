package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GenderNonbinary: ImageVector
    get() {
        if (_GenderNonbinary != null) {
            return _GenderNonbinary!!
        }
        _GenderNonbinary = ImageVector.Builder(
            name = "GenderNonbinary",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 100.13f)
                verticalLineTo(55.07f)
                lineToRelative(33.94f, 20.36f)
                arcToRelative(4f, 4f, 0f, true, false, 4.12f, -6.86f)
                lineTo(135.77f, 48f)
                lineToRelative(34.29f, -20.57f)
                arcToRelative(4f, 4f, 0f, true, false, -4.12f, -6.86f)
                lineTo(128f, 43.34f)
                lineTo(90.06f, 20.57f)
                arcToRelative(4f, 4f, 0f, true, false, -4.12f, 6.86f)
                lineTo(120.23f, 48f)
                lineTo(85.94f, 68.57f)
                arcToRelative(4f, 4f, 0f, false, false, 4.12f, 6.86f)
                lineTo(124f, 55.07f)
                verticalLineToRelative(45.06f)
                arcToRelative(68f, 68f, 0f, true, false, 8f, 0f)
                close()
                moveTo(128f, 228f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, -60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 128f, 228f)
                close()
            }
        }.build()
        return _GenderNonbinary!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNonbinary: ImageVector? = null
