package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gesture20: ImageVector
    get() {
        if (_Gesture20 != null) {
            return _Gesture20!!
        }
        _Gesture20 = ImageVector.Builder(
            name = "Gesture20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(3.5f, 16.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(5.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.3f, 1.43f)
                lineToRelative(9.06f, 4.1f)
                lineToRelative(-9.6f, 4.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.68f, 1.34f)
                lineToRelative(11f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.03f, -1.35f)
                lineTo(9.23f, 5.5f)
                horizontalLineToRelative(5.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Gesture20!!
    }

@Suppress("ObjectPropertyName")
private var _Gesture20: ImageVector? = null
