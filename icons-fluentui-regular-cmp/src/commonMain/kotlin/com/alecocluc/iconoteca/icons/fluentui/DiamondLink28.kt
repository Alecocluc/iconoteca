package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondLink28: ImageVector
    get() {
        if (_DiamondLink28 != null) {
            return _DiamondLink28!!
        }
        _DiamondLink28 = ImageVector.Builder(
            name = "DiamondLink28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.87f, 7.54f)
                arcToRelative(9.58f, 9.58f, 0f, false, true, 6.78f, 16.36f)
                lineToRelative(-1f, 1f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -5.3f, 0f)
                lineTo(3.1f, 16.65f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, -5.3f)
                lineToRelative(1f, -1f)
                arcToRelative(9.57f, 9.57f, 0f, false, true, 2.72f, -1.91f)
                curveToRelative(-0.14f, 0.6f, -0.23f, 1.23f, -0.27f, 1.85f)
                curveToRelative(-0.49f, 0.32f, -0.96f, 0.69f, -1.4f, 1.12f)
                lineToRelative(-1f, 1f)
                curveToRelative(-0.87f, 0.88f, -0.87f, 2.3f, 0f, 3.18f)
                lineToRelative(8.26f, 8.25f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(1f, -1f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, -6.32f, -13.78f)
                curveToRelative(0.14f, -0.52f, 0.34f, -1.03f, 0.6f, -1.52f)
                close()
                moveToRelative(0.48f, -4.44f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 5.3f, 0f)
                lineToRelative(8.25f, 8.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 5.3f)
                lineToRelative(-1f, 1f)
                arcToRelative(9.57f, 9.57f, 0f, false, true, -2.73f, 1.92f)
                curveToRelative(0.15f, -0.61f, 0.24f, -1.24f, 0.27f, -1.86f)
                curveToRelative(0.5f, -0.31f, 0.97f, -0.68f, 1.4f, -1.11f)
                lineToRelative(1f, -1f)
                curveToRelative(0.88f, -0.89f, 0.88f, -2.31f, 0f, -3.19f)
                lineTo(15.6f, 4.16f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineToRelative(-1f, 1f)
                arcToRelative(8.09f, 8.09f, 0f, false, false, 6.31f, 13.78f)
                arcToRelative(7.05f, 7.05f, 0f, false, true, -0.6f, 1.52f)
                arcTo(9.59f, 9.59f, 0f, false, true, 10.35f, 4.1f)
                lineToRelative(1f, -1f)
                close()
            }
        }.build()
        return _DiamondLink28!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink28: ImageVector? = null
