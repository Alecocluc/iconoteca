package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Users: ImageVector
    get() {
        if (_Users != null) {
            return _Users!!
        }
        _Users = ImageVector.Builder(
            name = "Users",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(107.19f, 159f)
                arcToRelative(56f, 56f, 0f, true, false, -46.38f, 0f)
                arcTo(91.83f, 91.83f, 0f, false, false, 6.88f, 197.81f)
                arcToRelative(4f, 4f, 0f, true, false, 6.7f, 4.37f)
                arcToRelative(84f, 84f, 0f, false, true, 140.84f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 6.7f, -4.37f)
                arcTo(91.83f, 91.83f, 0f, false, false, 107.19f, 159f)
                close()
                moveTo(36f, 108f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 36f, 108f)
                close()
                moveToRelative(212f, 95.35f)
                arcToRelative(4f, 4f, 0f, false, true, -5.53f, -1.17f)
                arcTo(83.81f, 83.81f, 0f, false, false, 172f, 164f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(48f, 48f, 0f, true, false, -17.82f, -92.58f)
                arcToRelative(4f, 4f, 0f, true, true, -3f, -7.43f)
                arcToRelative(56f, 56f, 0f, false, true, 44f, 103f)
                arcToRelative(91.83f, 91.83f, 0f, false, true, 53.93f, 38.86f)
                arcTo(4f, 4f, 0f, false, true, 248f, 203.35f)
                close()
            }
        }.build()
        return _Users!!
    }

@Suppress("ObjectPropertyName")
private var _Users: ImageVector? = null
