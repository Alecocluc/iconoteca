package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Spiral: ImageVector
    get() {
        if (_Spiral != null) {
            return _Spiral!!
        }
        _Spiral = ImageVector.Builder(
            name = "Spiral",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 144f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcTo(100.11f, 100.11f, 0f, false, false, 136f, 44f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, -92f, 92f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, 84f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, 76f, -76f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, -68f, -68f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, -60f, 60f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, -60f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, 68f, -68f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, 76f, 76f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, -84f, 84f)
                arcToRelative(92.1f, 92.1f, 0f, false, true, -92f, -92f)
                arcTo(100.11f, 100.11f, 0f, false, true, 136f, 36f)
                arcTo(108.12f, 108.12f, 0f, false, true, 244f, 144f)
                close()
            }
        }.build()
        return _Spiral!!
    }

@Suppress("ObjectPropertyName")
private var _Spiral: ImageVector? = null
