package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneOff16: ImageVector
    get() {
        if (_MegaphoneOff16 != null) {
            return _MegaphoneOff16!!
        }
        _MegaphoneOff16 = ImageVector.Builder(
            name = "MegaphoneOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.3f, 14f)
                lineToRelative(0.85f, 0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.3f, 5.02f)
                lineToRelative(-2.29f, 0.78f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 7.22f)
                verticalLineToRelative(1.56f)
                curveToRelative(0f, 0.65f, 0.4f, 1.22f, 1.02f, 1.42f)
                lineToRelative(1.98f, 0.68f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, 5.87f, 0.87f)
                lineToRelative(3.15f, 1.07f)
                lineToRelative(0.27f, 0.06f)
                close()
                moveTo(5f, 11.22f)
                lineToRelative(3.92f, 1.33f)
                arcTo(2f, 2f, 0f, false, true, 5f, 12f)
                verticalLineToRelative(-0.78f)
                close()
                moveToRelative(10f, 1.3f)
                curveToRelative(0f, 0.1f, -0.01f, 0.22f, -0.04f, 0.32f)
                lineTo(6.43f, 4.31f)
                lineToRelative(6.59f, -2.23f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15f, 3.5f)
                verticalLineToRelative(9.01f)
                close()
            }
        }.build()
        return _MegaphoneOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneOff16: ImageVector? = null
