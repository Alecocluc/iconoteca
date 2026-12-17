package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOneQuarter20: ImageVector
    get() {
        if (_StarOneQuarter20 != null) {
            return _StarOneQuarter20!!
        }
        _StarOneQuarter20 = ImageVector.Builder(
            name = "StarOneQuarter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.9f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineTo(8f, 5.13f)
                lineToRelative(-0.83f, 1.68f)
                lineToRelative(-4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, 1.7f)
                lineToRelative(3.13f, 3.05f)
                lineToRelative(-0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineTo(10f, 15.51f)
                lineToRelative(3.86f, 2.03f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, -1.05f)
                lineToRelative(-0.73f, -4.3f)
                lineToRelative(3.12f, -3.05f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -1.7f)
                lineToRelative(-4.32f, -0.63f)
                lineTo(10.9f, 2.9f)
                close()
                moveTo(8f, 15.43f)
                verticalLineTo(7.37f)
                arcToRelative(1f, 1f, 0f, false, false, 0.07f, -0.12f)
                lineTo(10f, 3.35f)
                lineToRelative(1.93f, 3.9f)
                curveToRelative(0.15f, 0.3f, 0.43f, 0.5f, 0.76f, 0.55f)
                lineToRelative(4.31f, 0.63f)
                lineToRelative(-3.12f, 3.04f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, 0.89f)
                lineToRelative(0.74f, 4.3f)
                lineToRelative(-3.86f, -2.03f)
                arcToRelative(1f, 1f, 0f, false, false, -0.93f, 0f)
                lineToRelative(-1.54f, 0.8f)
                close()
            }
        }.build()
        return _StarOneQuarter20!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter20: ImageVector? = null
