package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ReadCvLogo: ImageVector
    get() {
        if (_ReadCvLogo != null) {
            return _ReadCvLogo!!
        }
        _ReadCvLogo = ImageVector.Builder(
            name = "ReadCvLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.43f, 41.22f)
                lineToRelative(-130.25f, -23f)
                arcTo(14f, 14f, 0f, false, false, 64f, 29.58f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(14f, 14f, 0f, false, false, 11.36f, 16.22f)
                lineToRelative(130.25f, 23f)
                horizontalLineToRelative(0f)
                arcToRelative(13.64f, 13.64f, 0f, false, false, 2.46f, 0.22f)
                arcTo(14f, 14f, 0f, false, false, 192f, 226.42f)
                lineToRelative(29.75f, -169f)
                arcTo(14f, 14f, 0f, false, false, 210.43f, 41.22f)
                close()
                moveTo(210f, 55.36f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(2f, 2f, 0f, false, true, -0.82f, 1.3f)
                arcToRelative(2f, 2f, 0f, false, true, -1.49f, 0.33f)
                lineTo(47.65f, 203f)
                arcTo(2f, 2f, 0f, false, true, 46f, 200.64f)
                lineToRelative(29.75f, -169f)
                arcToRelative(2f, 2f, 0f, false, true, 0.82f, -1.3f)
                arcTo(2.06f, 2.06f, 0f, false, true, 78.1f, 30f)
                lineTo(208.35f, 53f)
                arcTo(2f, 2f, 0f, false, true, 210f, 55.36f)
                close()
                moveTo(186.11f, 75.51f)
                arcToRelative(6f, 6f, 0f, false, true, -5.9f, 5f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, -1.05f, -0.09f)
                lineToRelative(-83f, -14.66f)
                arcToRelative(6f, 6f, 0f, true, true, 2.09f, -11.81f)
                lineToRelative(83f, 14.65f)
                arcTo(6f, 6f, 0f, false, true, 186.11f, 75.51f)
                close()
                moveTo(180.56f, 107f)
                arcToRelative(6f, 6f, 0f, false, true, -5.9f, 5f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -1f, -0.1f)
                lineToRelative(-83f, -14.65f)
                arcToRelative(6f, 6f, 0f, false, true, 2.09f, -11.82f)
                lineToRelative(83f, 14.66f)
                arcTo(6f, 6f, 0f, false, true, 180.56f, 107f)
                close()
                moveToRelative(-47f, 24.19f)
                arcToRelative(6f, 6f, 0f, false, true, -5.91f, 4.95f)
                arcToRelative(6.38f, 6.38f, 0f, false, true, -1.05f, -0.09f)
                lineToRelative(-41.49f, -7.33f)
                arcToRelative(6f, 6f, 0f, true, true, 2.09f, -11.81f)
                lineToRelative(41.49f, 7.32f)
                arcTo(6f, 6f, 0f, false, true, 133.53f, 131.22f)
                close()
            }
        }.build()
        return _ReadCvLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ReadCvLogo: ImageVector? = null
