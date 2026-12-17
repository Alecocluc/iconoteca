package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Club: ImageVector
    get() {
        if (_Club != null) {
            return _Club!!
        }
        _Club = ImageVector.Builder(
            name = "Club",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.79f, 84.06f)
                arcToRelative(60f, 60f, 0f, true, false, -117.58f, 0f)
                arcToRelative(60f, 60f, 0f, true, false, 19f, 117.73f)
                lineToRelative(-4f, 19.86f)
                arcTo(12f, 12f, 0f, false, false, 96f, 236f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 11.77f, -14.35f)
                lineToRelative(-4f, -19.86f)
                arcToRelative(60f, 60f, 0f, true, false, 19f, -117.73f)
                close()
                moveTo(184f, 180f)
                arcToRelative(35.88f, 35.88f, 0f, false, true, -24.78f, -9.88f)
                arcToRelative(12f, 12f, 0f, false, false, -20f, 11.06f)
                lineTo(145.36f, 212f)
                horizontalLineTo(110.64f)
                lineToRelative(6.16f, -30.82f)
                arcToRelative(12f, 12f, 0f, false, false, -20f, -11.06f)
                arcToRelative(36f, 36f, 0f, true, true, -12.65f, -60f)
                arcToRelative(12f, 12f, 0f, false, false, 14f, -18f)
                arcTo(35.68f, 35.68f, 0f, false, true, 92f, 72f)
                arcToRelative(36f, 36f, 0f, true, true, 65.88f, 20.08f)
                arcToRelative(12f, 12f, 0f, false, false, 14f, 18f)
                arcTo(36f, 36f, 0f, true, true, 184f, 180f)
                close()
            }
        }.build()
        return _Club!!
    }

@Suppress("ObjectPropertyName")
private var _Club: ImageVector? = null
