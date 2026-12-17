package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LiveOff16: ImageVector
    get() {
        if (_LiveOff16 != null) {
            return _LiveOff16!!
        }
        _LiveOff16 = ImageVector.Builder(
            name = "LiveOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.32f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.1f, 9f)
                lineTo(8f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                lineToRelative(0.01f, -0.11f)
                lineToRelative(-1.16f, -1.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.39f, 3.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 1.06f)
                arcToRelative(4f, 4f, 0f, false, true, -0.4f, -5.18f)
                lineTo(3.7f, 4.57f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.41f, 7.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(7f, 7f, 0f, false, true, -0.42f, -9.44f)
                lineTo(1.15f, 2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(10.74f, 1.73f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 0.88f, 8.82f)
                lineToRelative(-1.09f, -1.08f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.85f, -6.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(9.77f, 5.17f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 0.8f, 4.51f)
                lineTo(10.45f, 8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.68f, -2.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _LiveOff16!!
    }

@Suppress("ObjectPropertyName")
private var _LiveOff16: ImageVector? = null
