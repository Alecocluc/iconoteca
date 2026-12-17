package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LiveOff24: ImageVector
    get() {
        if (_LiveOff24 != null) {
            return _LiveOff24!!
        }
        _LiveOff24 = ImageVector.Builder(
            name = "LiveOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.2f, 2.2f)
                arcToRelative(10f, 10f, 0f, false, false, 0.5f, 13.6f)
                arcTo(0.75f, 0.75f, 0f, true, false, 6f, 18f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -0.5f, -11.47f)
                lineToRelative(1.77f, 1.78f)
                arcToRelative(6f, 6f, 0f, false, false, 0.5f, 7.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.49f, -5.79f)
                lineToRelative(2.22f, 2.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.84f, 1.84f)
                lineToRelative(8.33f, 8.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(16.1f, 13.99f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(10f, 10f, 0f, false, false, -1.4f, -12.38f)
                arcTo(0.75f, 0.75f, 0f, false, false, 18f, 5.99f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 1.38f, 10.22f)
                close()
                moveToRelative(-3.03f, -3.04f)
                lineToRelative(1.18f, 1.17f)
                arcToRelative(6f, 6f, 0f, false, false, -1.29f, -6.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 1.17f, 4.35f)
                close()
            }
        }.build()
        return _LiveOff24!!
    }

@Suppress("ObjectPropertyName")
private var _LiveOff24: ImageVector? = null
