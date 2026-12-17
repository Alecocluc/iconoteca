package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SmileySad: ImageVector
    get() {
        if (_SmileySad != null) {
            return _SmileySad!!
        }
        _SmileySad = ImageVector.Builder(
            name = "SmileySad",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(76f, 108f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 76f, 108f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 108f)
                close()
                moveToRelative(-3.26f, 57f)
                arcToRelative(12f, 12f, 0f, false, true, -19.48f, 14f)
                arcToRelative(36f, 36f, 0f, false, false, -58.52f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -19.48f, -14f)
                arcToRelative(60f, 60f, 0f, false, true, 97.48f, 0f)
                close()
            }
        }.build()
        return _SmileySad!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySad: ImageVector? = null
