package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FastForwardCircle: ImageVector
    get() {
        if (_FastForwardCircle != null) {
            return _FastForwardCircle!!
        }
        _FastForwardCircle = ImageVector.Builder(
            name = "FastForwardCircle",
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
                moveToRelative(63.33f, -95f)
                lineToRelative(-48f, -32f)
                arcTo(6f, 6f, 0f, false, false, 134f, 96f)
                verticalLineToRelative(26.12f)
                lineTo(87.33f, 91f)
                arcTo(6f, 6f, 0f, false, false, 78f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, 5f)
                lineTo(134f, 133.88f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, 5f)
                lineToRelative(48f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10f)
                close()
                moveTo(90f, 148.79f)
                verticalLineTo(107.21f)
                lineTo(121.18f, 128f)
                close()
                moveToRelative(56f, 0f)
                verticalLineTo(107.21f)
                lineTo(177.18f, 128f)
                close()
            }
        }.build()
        return _FastForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FastForwardCircle: ImageVector? = null
