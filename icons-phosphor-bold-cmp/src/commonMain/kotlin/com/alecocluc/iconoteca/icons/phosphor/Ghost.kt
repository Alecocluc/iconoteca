package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Ghost: ImageVector
    get() {
        if (_Ghost != null) {
            return _Ghost!!
        }
        _Ghost = ImageVector.Builder(
            name = "Ghost",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 116f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 116f, 116f)
                close()
                moveToRelative(40f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 156f, 100f)
                close()
                moveToRelative(72f, 20f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -19.6f, 9.29f)
                lineTo(186.67f, 207.5f)
                lineToRelative(-21.74f, 17.79f)
                arcToRelative(12f, 12f, 0f, false, true, -15.2f, 0f)
                lineTo(128f, 207.5f)
                lineToRelative(-21.73f, 17.79f)
                arcToRelative(12f, 12f, 0f, false, true, -15.2f, 0f)
                lineTo(69.33f, 207.5f)
                lineTo(47.6f, 225.29f)
                arcTo(12f, 12f, 0f, false, true, 28f, 216f)
                verticalLineTo(120f)
                arcToRelative(100f, 100f, 0f, false, true, 200f, 0f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(76f, 76f, 0f, false, false, -152f, 0f)
                verticalLineToRelative(70.68f)
                lineToRelative(9.73f, -8f)
                arcToRelative(12f, 12f, 0f, false, true, 15.2f, 0f)
                lineTo(98.67f, 200.5f)
                lineToRelative(21.73f, -17.79f)
                arcToRelative(12f, 12f, 0f, false, true, 15.2f, 0f)
                lineToRelative(21.73f, 17.79f)
                lineToRelative(21.74f, -17.79f)
                arcToRelative(12f, 12f, 0f, false, true, 15.2f, 0f)
                lineToRelative(9.73f, 8f)
                close()
            }
        }.build()
        return _Ghost!!
    }

@Suppress("ObjectPropertyName")
private var _Ghost: ImageVector? = null
