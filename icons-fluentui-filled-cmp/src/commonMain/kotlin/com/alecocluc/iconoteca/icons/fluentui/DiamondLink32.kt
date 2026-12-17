package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondLink32: ImageVector
    get() {
        if (_DiamondLink32 != null) {
            return _DiamondLink32!!
        }
        _DiamondLink32 = ImageVector.Builder(
            name = "DiamondLink32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.6f, 8.36f)
                arcToRelative(11.22f, 11.22f, 0f, false, true, 7.22f, 18.68f)
                lineToRelative(-0.4f, 0.42f)
                lineToRelative(-1.24f, 1.23f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.36f, 0f)
                lineToRelative(-9.5f, -9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.37f)
                lineToRelative(1.22f, -1.23f)
                curveToRelative(0.79f, -0.78f, 1.66f, -1.42f, 2.58f, -1.93f)
                arcToRelative(12.78f, 12.78f, 0f, false, false, -0.3f, 3.23f)
                curveToRelative(-0.18f, 0.15f, -0.35f, 0.3f, -0.5f, 0.47f)
                lineToRelative(-1.23f, 1.23f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineToRelative(9.5f, 9.5f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(1.22f, -1.22f)
                arcTo(8.72f, 8.72f, 0f, false, false, 12.5f, 10.8f)
                curveToRelative(0.2f, -0.86f, 0.57f, -1.69f, 1.1f, -2.44f)
                close()
                moveToRelative(-0.78f, -5.05f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 0f)
                lineToRelative(9.5f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.37f)
                lineToRelative(-1.22f, 1.23f)
                curveToRelative(-0.78f, 0.78f, -1.65f, 1.42f, -2.58f, 1.92f)
                curveToRelative(0.24f, -1.06f, 0.34f, -2.14f, 0.3f, -3.23f)
                curveToRelative(0.18f, -0.14f, 0.35f, -0.3f, 0.51f, -0.46f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.83f)
                lineToRelative(-9.5f, -9.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2.83f, 0f)
                lineTo(13.36f, 6.3f)
                arcToRelative(8.72f, 8.72f, 0f, false, false, 6.14f, 14.88f)
                curveToRelative(-0.2f, 0.86f, -0.57f, 1.7f, -1.1f, 2.45f)
                arcToRelative(11.22f, 11.22f, 0f, false, true, -6.82f, -19.1f)
                lineToRelative(1.24f, -1.23f)
                close()
            }
        }.build()
        return _DiamondLink32!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink32: ImageVector? = null
