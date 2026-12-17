package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinkSimple: ImageVector
    get() {
        if (_LinkSimple != null) {
            return _LinkSimple!!
        }
        _LinkSimple = ImageVector.Builder(
            name = "LinkSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.84f, 93.16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-64f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(64f, -64f)
                arcTo(4f, 4f, 0f, false, true, 162.84f, 93.16f)
                close()
                moveToRelative(49.95f, -49.95f)
                arcToRelative(52.07f, 52.07f, 0f, false, false, -73.56f, 0f)
                lineTo(109.17f, 73.27f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 5.66f)
                lineToRelative(30.07f, -30.06f)
                arcToRelative(44f, 44f, 0f, false, true, 62.24f, 62.24f)
                lineToRelative(-30.07f, 30.06f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(30.07f, -30.06f)
                arcTo(52.07f, 52.07f, 0f, false, false, 212.79f, 43.21f)
                close()
                moveTo(141.17f, 177.06f)
                lineToRelative(-30.06f, 30.07f)
                arcToRelative(44f, 44f, 0f, false, true, -62.24f, -62.24f)
                lineToRelative(30.06f, -30.06f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineTo(43.21f, 139.23f)
                arcToRelative(52f, 52f, 0f, false, false, 73.56f, 73.56f)
                lineToRelative(30.06f, -30.07f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _LinkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimple: ImageVector? = null
