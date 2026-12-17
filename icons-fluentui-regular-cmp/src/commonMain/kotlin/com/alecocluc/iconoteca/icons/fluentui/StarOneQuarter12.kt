package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOneQuarter12: ImageVector
    get() {
        if (_StarOneQuarter12 != null) {
            return _StarOneQuarter12!!
        }
        _StarOneQuarter12 = ImageVector.Builder(
            name = "StarOneQuarter12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.72f, 1.55f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -1.44f, 0f)
                lineTo(4.18f, 3.8f)
                lineToRelative(-2.5f, 0.36f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.44f, 1.36f)
                lineToRelative(1.8f, 1.76f)
                lineToRelative(-0.42f, 2.47f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, 0f, 0.26f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 1.16f, 0.59f)
                lineTo(6f, 9.43f)
                lineToRelative(2.22f, 1.17f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 1.17f, -0.85f)
                lineToRelative(-0.43f, -2.47f)
                lineToRelative(1.8f, -1.76f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.44f, -1.36f)
                lineTo(7.83f, 3.8f)
                lineTo(6.72f, 1.55f)
                close()
                moveTo(5f, 8.82f)
                verticalLineTo(4.38f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 0.02f, -0.04f)
                lineTo(6f, 2.35f)
                lineToRelative(0.98f, 1.99f)
                curveToRelative(0.12f, 0.23f, 0.34f, 0.4f, 0.6f, 0.43f)
                lineToRelative(2.2f, 0.32f)
                lineToRelative(-1.6f, 1.54f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.22f, 0.71f)
                lineToRelative(0.37f, 2.18f)
                lineTo(6.37f, 8.5f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.74f, 0f)
                lineTo(5f, 8.82f)
                close()
            }
        }.build()
        return _StarOneQuarter12!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter12: ImageVector? = null
