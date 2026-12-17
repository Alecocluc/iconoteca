package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondLink24: ImageVector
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
                moveTo(9.63f, 6.33f)
                arcToRelative(8.38f, 8.38f, 0f, false, true, 5.6f, 14.29f)
                lineToRelative(-0.93f, 0.93f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(2.45f, 14.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(0.93f, -0.93f)
                arcTo(8.36f, 8.36f, 0f, false, true, 5.56f, 7.2f)
                arcToRelative(9.41f, 9.41f, 0f, false, false, -0.23f, 1.89f)
                curveToRelative(-0.31f, 0.22f, -0.61f, 0.47f, -0.89f, 0.74f)
                lineToRelative(-0.93f, 0.93f)
                curveToRelative(-0.68f, 0.69f, -0.68f, 1.8f, 0f, 2.48f)
                lineToRelative(7.25f, 7.25f)
                curveToRelative(0.68f, 0.68f, 1.8f, 0.68f, 2.48f, 0f)
                lineToRelative(0.92f, -0.93f)
                arcTo(6.88f, 6.88f, 0f, false, false, 9.01f, 7.83f)
                curveToRelative(0.13f, -0.52f, 0.34f, -1.03f, 0.62f, -1.5f)
                close()
                moveToRelative(0.07f, -3.88f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(7.24f, 7.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-0.93f, 0.93f)
                arcToRelative(8.36f, 8.36f, 0f, false, true, -2.17f, 1.56f)
                curveToRelative(0.14f, -0.62f, 0.22f, -1.25f, 0.24f, -1.88f)
                curveToRelative(0.3f, -0.22f, 0.6f, -0.47f, 0.87f, -0.74f)
                lineToRelative(0.93f, -0.93f)
                curveToRelative(0.69f, -0.69f, 0.69f, -1.8f, 0f, -2.48f)
                lineToRelative(-7.24f, -7.25f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineToRelative(-0.93f, 0.93f)
                arcToRelative(6.88f, 6.88f, 0f, false, false, 5.16f, 11.73f)
                arcToRelative(5.84f, 5.84f, 0f, false, true, -0.62f, 1.5f)
                arcToRelative(8.38f, 8.38f, 0f, false, true, -5.6f, -14.29f)
                lineToRelative(0.93f, -0.93f)
                close()
            }
        }.build()
        return _DiamondLink24!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink24: ImageVector? = null
