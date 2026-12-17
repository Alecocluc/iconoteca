package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserCircle: ImageVector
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
                moveTo(172f, 120f)
                arcToRelative(44f, 44f, 0f, true, true, -44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 172f, 120f)
                close()
                moveToRelative(60f, 8f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88.09f, 88.09f, 0f, false, false, -91.47f, -87.93f)
                curveTo(77.43f, 41.89f, 39.87f, 81.12f, 40f, 128.25f)
                arcToRelative(87.65f, 87.65f, 0f, false, false, 22.24f, 58.16f)
                arcTo(79.71f, 79.71f, 0f, false, true, 84f, 165.1f)
                arcToRelative(4f, 4f, 0f, false, true, 4.83f, 0.32f)
                arcToRelative(59.83f, 59.83f, 0f, false, false, 78.28f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4.83f, -0.32f)
                arcToRelative(79.71f, 79.71f, 0f, false, true, 21.79f, 21.31f)
                arcTo(87.62f, 87.62f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _UserCircle!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircle: ImageVector? = null
