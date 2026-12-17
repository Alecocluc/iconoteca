package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserSwitch: ImageVector
    get() {
        if (_UserSwitch != null) {
            return _UserSwitch!!
        }
        _UserSwitch = ImageVector.Builder(
            name = "UserSwitch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.49f, 140.49f)
                lineToRelative(-20f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-20f, -20f)
                arcToRelative(12f, 12f, 0f, false, true, 16.32f, -17.57f)
                arcTo(84f, 84f, 0f, false, false, 62.42f, 75.5f)
                arcToRelative(12f, 12f, 0f, false, true, -18.73f, -15f)
                arcToRelative(108f, 108f, 0f, false, true, 192.2f, 62.69f)
                arcToRelative(12f, 12f, 0f, false, true, 16.6f, 17.31f)
                close()
                moveToRelative(-40.18f, 55f)
                arcToRelative(108f, 108f, 0f, false, true, -192.2f, -62.69f)
                arcToRelative(12f, 12f, 0f, false, true, -16.6f, -17.31f)
                lineToRelative(20f, -20f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(20f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, -16.32f, 17.57f)
                arcToRelative(83.55f, 83.55f, 0f, false, false, 17.88f, 46.86f)
                arcToRelative(83.48f, 83.48f, 0f, false, true, 29f, -23.42f)
                arcToRelative(52f, 52f, 0f, true, true, 74f, 0f)
                arcTo(83.39f, 83.39f, 0f, false, true, 194f, 180f)
                arcToRelative(12f, 12f, 0f, false, true, 18.3f, 15.49f)
                close()
                moveTo(128f, 148f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(83.6f, 83.6f, 0f, false, false, 48.48f, -15.37f)
                arcToRelative(60f, 60f, 0f, false, false, -96.91f, -0.06f)
                arcTo(83.53f, 83.53f, 0f, false, false, 128f, 212f)
                close()
            }
        }.build()
        return _UserSwitch!!
    }

@Suppress("ObjectPropertyName")
private var _UserSwitch: ImageVector? = null
