package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneOff24: ImageVector
    get() {
        if (_MegaphoneOff24 != null) {
            return _MegaphoneOff24!!
        }
        _MegaphoneOff24 = ImageVector.Builder(
            name = "MegaphoneOff24",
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
                lineToRelative(4.5f, 4.5f)
                lineToRelative(-3.11f, 0.93f)
                arcTo(2.25f, 2.25f, 0f, false, false, 2f, 10.87f)
                verticalLineToRelative(2.26f)
                curveToRelative(0f, 1f, 0.65f, 1.87f, 1.6f, 2.16f)
                lineToRelative(2.4f, 0.7f)
                verticalLineToRelative(0.7f)
                arcToRelative(4f, 4f, 0f, false, false, 7.6f, 1.57f)
                lineToRelative(5.12f, 1.52f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(7.5f, 16.44f)
                lineToRelative(4.62f, 1.38f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 16.5f)
                verticalLineToRelative(-0.06f)
                close()
                moveToRelative(14.5f, 1.3f)
                curveToRelative(0f, 0.32f, -0.07f, 0.62f, -0.18f, 0.9f)
                lineTo(10f, 6.8f)
                lineToRelative(9.1f, -2.7f)
                arcTo(2.25f, 2.25f, 0f, false, true, 22f, 6.26f)
                verticalLineToRelative(11.48f)
                close()
            }
        }.build()
        return _MegaphoneOff24!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneOff24: ImageVector? = null
