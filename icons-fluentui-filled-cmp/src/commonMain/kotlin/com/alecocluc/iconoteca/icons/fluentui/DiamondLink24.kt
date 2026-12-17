package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondLink24: ImageVector
    get() {
        if (_DiamondLink24 != null) {
            return _DiamondLink24!!
        }
        _DiamondLink24 = ImageVector.Builder(
            name = "DiamondLink24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.23f, 6.27f)
                arcToRelative(8.38f, 8.38f, 0f, false, true, 5.09f, 14.25f)
                lineToRelative(-1.03f, 1.03f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(2.46f, 14.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(1.02f, -1.02f)
                curveToRelative(0.61f, -0.61f, 1.3f, -1.1f, 2.02f, -1.49f)
                curveToRelative(-0.2f, 0.84f, -0.28f, 1.71f, -0.25f, 2.58f)
                curveToRelative(-0.12f, 0.1f, -0.24f, 0.21f, -0.35f, 0.33f)
                lineTo(3.85f, 11.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.77f)
                lineToRelative(7.25f, 7.25f)
                curveToRelative(0.49f, 0.49f, 1.28f, 0.49f, 1.77f, 0f)
                lineToRelative(1.02f, -1.02f)
                arcTo(6.38f, 6.38f, 0f, false, false, 9.36f, 8.23f)
                curveToRelative(0.15f, -0.7f, 0.44f, -1.36f, 0.87f, -1.96f)
                close()
                moveTo(9.7f, 2.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(7.24f, 7.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-1f, 1f)
                verticalLineToRelative(0.01f)
                curveToRelative(-0.62f, 0.61f, -1.3f, 1.1f, -2.03f, 1.5f)
                curveToRelative(0.2f, -0.85f, 0.29f, -1.72f, 0.25f, -2.59f)
                lineToRelative(0.36f, -0.32f)
                lineToRelative(1f, -1.02f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-7.24f, -7.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 0f)
                lineToRelative(-1f, 1f)
                arcToRelative(6.38f, 6.38f, 0f, false, false, 4.53f, 10.9f)
                curveToRelative(-0.15f, 0.68f, -0.44f, 1.35f, -0.87f, 1.95f)
                arcTo(8.38f, 8.38f, 0f, false, true, 8.68f, 3.47f)
                lineTo(9.7f, 2.45f)
                close()
            }
        }.build()
        return _DiamondLink24!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink24: ImageVector? = null
