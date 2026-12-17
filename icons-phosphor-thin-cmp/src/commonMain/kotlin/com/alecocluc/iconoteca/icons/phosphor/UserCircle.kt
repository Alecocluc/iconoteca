package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserCircle: ImageVector
    get() {
        if (_UserCircle != null) {
            return _UserCircle!!
        }
        _UserCircle = ImageVector.Builder(
            name = "UserCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveTo(68.87f, 198.42f)
                arcToRelative(68f, 68f, 0f, false, true, 118.26f, 0f)
                arcToRelative(91.8f, 91.8f, 0f, false, true, -118.26f, 0f)
                close()
                moveToRelative(124.3f, -5.55f)
                arcToRelative(75.61f, 75.61f, 0f, false, false, -44.51f, -34f)
                arcToRelative(44f, 44f, 0f, true, false, -41.32f, 0f)
                arcToRelative(75.61f, 75.61f, 0f, false, false, -44.51f, 34f)
                arcToRelative(92f, 92f, 0f, true, true, 130.34f, 0f)
                close()
                moveTo(128f, 156f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _UserCircle!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircle: ImageVector? = null
