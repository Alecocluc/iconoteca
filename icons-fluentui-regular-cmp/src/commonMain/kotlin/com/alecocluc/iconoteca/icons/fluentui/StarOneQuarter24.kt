package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOneQuarter24: ImageVector
    get() {
        if (_StarOneQuarter24 != null) {
            return _StarOneQuarter24!!
        }
        _StarOneQuarter24 = ImageVector.Builder(
            name = "StarOneQuarter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.2f, 3.1f)
                curveToRelative(-0.49f, -1f, -1.92f, -1f, -2.41f, 0f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineToRelative(1.72f, -0.9f)
                lineToRelative(3f, -1.58f)
                lineToRelative(4.71f, 2.48f)
                curveToRelative(1f, 0.52f, 2.15f, -0.32f, 1.96f, -1.42f)
                lineToRelative(-0.9f, -5.25f)
                lineToRelative(3.82f, -3.72f)
                curveToRelative(0.8f, -0.78f, 0.36f, -2.14f, -0.75f, -2.3f)
                lineToRelative(-5.27f, -0.77f)
                lineTo(13.2f, 3.1f)
                close()
                moveTo(9f, 18.74f)
                verticalLineTo(9.28f)
                curveToRelative(0.32f, -0.12f, 0.59f, -0.35f, 0.74f, -0.67f)
                lineTo(12f, 4.04f)
                lineToRelative(2.26f, 4.57f)
                curveToRelative(0.2f, 0.4f, 0.57f, 0.68f, 1.01f, 0.74f)
                lineToRelative(5.05f, 0.74f)
                lineToRelative(-3.65f, 3.56f)
                curveToRelative(-0.32f, 0.3f, -0.46f, 0.76f, -0.39f, 1.2f)
                lineToRelative(0.86f, 5.02f)
                lineToRelative(-4.51f, -2.37f)
                curveToRelative(-0.4f, -0.2f, -0.87f, -0.2f, -1.26f, 0f)
                lineTo(9f, 18.74f)
                close()
            }
        }.build()
        return _StarOneQuarter24!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter24: ImageVector? = null
