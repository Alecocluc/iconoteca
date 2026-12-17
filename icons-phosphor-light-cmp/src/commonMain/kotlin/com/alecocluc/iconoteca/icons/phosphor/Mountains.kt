package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Mountains: ImageVector
    get() {
        if (_Mountains != null) {
            return _Mountains!!
        }
        _Mountains = ImageVector.Builder(
            name = "Mountains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 78f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, -26f)
                arcTo(26f, 26f, 0f, false, false, 164f, 78f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, 14f)
                arcTo(14f, 14f, 0f, false, true, 164f, 38f)
                close()
                moveToRelative(89.16f, 158.94f)
                lineTo(198.6f, 104.86f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -12f, -6.86f)
                horizontalLineToRelative(0f)
                arcToRelative(13.88f, 13.88f, 0f, false, false, -12f, 6.86f)
                lineToRelative(-27.88f, 47.05f)
                lineToRelative(-46.56f, -79f)
                arcToRelative(14f, 14f, 0f, false, false, -24.13f, 0f)
                lineTo(2.83f, 197f)
                arcTo(6f, 6f, 0f, false, false, 8f, 206f)
                horizontalLineTo(248f)
                arcToRelative(6f, 6f, 0f, false, false, 5.16f, -9.06f)
                close()
                moveTo(86.27f, 79f)
                arcToRelative(2f, 2f, 0f, false, true, 3.46f, 0f)
                lineToRelative(25.34f, 43f)
                horizontalLineTo(60.93f)
                close()
                moveTo(18.5f, 194f)
                lineToRelative(35.36f, -60f)
                horizontalLineToRelative(68.29f)
                lineToRelative(19.3f, 32.77f)
                lineToRelative(0f, 0f)
                lineToRelative(16f, 27.2f)
                close()
                moveToRelative(152.93f, 0f)
                lineToRelative(-17.85f, -30.29f)
                lineTo(184.83f, 111f)
                arcToRelative(2f, 2f, 0f, false, true, 1.72f, -1f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, 1.72f, 1f)
                lineToRelative(49.2f, 83f)
                close()
            }
        }.build()
        return _Mountains!!
    }

@Suppress("ObjectPropertyName")
private var _Mountains: ImageVector? = null
