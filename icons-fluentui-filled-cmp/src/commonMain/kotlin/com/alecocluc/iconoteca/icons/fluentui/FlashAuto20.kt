package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashAuto20: ImageVector
    get() {
        if (_FlashAuto20 != null) {
            return _FlashAuto20!!
        }
        _FlashAuto20 = ImageVector.Builder(
            name = "FlashAuto20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.21f, 2f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.02f, 0.77f)
                lineToRelative(-2.25f, 7.87f)
                curveToRelative(-0.2f, 0.68f, 0.32f, 1.36f, 1.02f, 1.36f)
                horizontalLineToRelative(1.27f)
                lineToRelative(-1.17f, 4.68f)
                curveToRelative(-0.26f, 1.05f, 1.04f, 1.78f, 1.8f, 1f)
                lineToRelative(4.82f, -4.93f)
                lineToRelative(1.42f, -3.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.6f, -0.37f)
                curveToRelative(0.38f, -0.68f, -0.08f, -1.6f, -0.93f, -1.6f)
                horizontalLineTo(12.2f)
                lineToRelative(1.26f, -3.6f)
                curveToRelative(0.23f, -0.69f, -0.28f, -1.4f, -1f, -1.4f)
                horizontalLineTo(7.2f)
                close()
                moveToRelative(7.29f, 7f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, 0.36f)
                lineToRelative(-1f, -2.68f)
                horizontalLineToRelative(-3.06f)
                lineToRelative(-1f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(3f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 14.5f, 9f)
                close()
                moveToRelative(1.15f, 5f)
                lineToRelative(-1.15f, -3.08f)
                lineTo(13.35f, 14f)
                horizontalLineToRelative(2.3f)
                close()
            }
        }.build()
        return _FlashAuto20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashAuto20: ImageVector? = null
