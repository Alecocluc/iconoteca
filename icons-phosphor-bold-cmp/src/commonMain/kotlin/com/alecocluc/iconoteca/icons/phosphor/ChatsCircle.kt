package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatsCircle: ImageVector
    get() {
        if (_ChatsCircle != null) {
            return _ChatsCircle!!
        }
        _ChatsCircle = ImageVector.Builder(
            name = "ChatsCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.06f, 187.69f)
                arcTo(84f, 84f, 0f, false, false, 172.29f, 68.9f)
                arcTo(84f, 84f, 0f, true, false, 19.94f, 139.69f)
                lineTo(12.7f, 165.05f)
                arcTo(18f, 18f, 0f, false, false, 35f, 187.3f)
                lineToRelative(25.36f, -7.24f)
                arcToRelative(84.27f, 84.27f, 0f, false, false, 23.36f, 7f)
                arcToRelative(84.05f, 84.05f, 0f, false, false, 112f, 41f)
                lineToRelative(25.36f, 7.24f)
                arcToRelative(18f, 18f, 0f, false, false, 22.25f, -22.25f)
                close()
                moveTo(28.36f, 164.22f)
                close()
                moveToRelative(33.17f, -9f)
                arcToRelative(12f, 12f, 0f, false, false, -3.3f, 0.46f)
                lineToRelative(-19.49f, 5.57f)
                lineToRelative(5.57f, -19.49f)
                arcToRelative(12f, 12f, 0f, false, false, -1f, -9.05f)
                arcToRelative(60f, 60f, 0f, true, true, 24f, 24f)
                arcTo(11.91f, 11.91f, 0f, false, false, 61.53f, 155.23f)
                close()
                moveToRelative(150.16f, 34.54f)
                lineToRelative(5.57f, 19.49f)
                lineToRelative(-19.49f, -5.57f)
                arcToRelative(12f, 12f, 0f, false, false, -9.05f, 1f)
                arcTo(60.06f, 60.06f, 0f, false, true, 111f, 186.63f)
                arcToRelative(83.93f, 83.93f, 0f, false, false, 68.55f, -91.37f)
                arcToRelative(60f, 60f, 0f, false, true, 33.16f, 85.46f)
                arcTo(12f, 12f, 0f, false, false, 211.69f, 189.77f)
                close()
            }
        }.build()
        return _ChatsCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsCircle: ImageVector? = null
