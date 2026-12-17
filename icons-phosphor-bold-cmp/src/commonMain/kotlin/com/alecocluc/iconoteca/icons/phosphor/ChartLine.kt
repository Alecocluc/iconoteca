package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartLine: ImageVector
    get() {
        if (_ChartLine != null) {
            return _ChartLine!!
        }
        _ChartLine = ImageVector.Builder(
            name = "ChartLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(85.55f)
                lineTo(88.1f, 95f)
                arcToRelative(12f, 12f, 0f, false, true, 15.1f, -0.57f)
                lineToRelative(56.22f, 42.16f)
                lineTo(216.1f, 87f)
                arcTo(12f, 12f, 0f, true, true, 231.9f, 105f)
                lineToRelative(-64f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -15.1f, 0.57f)
                lineTo(96.58f, 119.44f)
                lineTo(44f, 165.45f)
                verticalLineTo(196f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 208f)
                close()
            }
        }.build()
        return _ChartLine!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLine: ImageVector? = null
