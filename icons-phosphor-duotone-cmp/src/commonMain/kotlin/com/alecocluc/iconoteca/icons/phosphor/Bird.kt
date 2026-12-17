package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bird: ImageVector
    get() {
        if (_Bird != null) {
            return _Bird!!
        }
        _Bird = ImageVector.Builder(
            name = "Bird",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 80f)
                lineTo(208f, 96f)
                verticalLineToRelative(24f)
                arcToRelative(96f, 96f, 0f, false, true, -96f, 96f)
                horizontalLineTo(8f)
                lineTo(104f, 96f)
                verticalLineTo(76f)
                arcTo(52f, 52f, 0f, false, true, 206.33f, 62.89f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 68f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 68f)
                close()
                moveToRelative(-50.88f, 61.85f)
                arcToRelative(8f, 8f, 0f, false, false, -11.27f, 1f)
                lineToRelative(-40f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 12.3f, 10.24f)
                lineToRelative(40f, -48f)
                arcTo(8f, 8f, 0f, false, false, 125.12f, 129.85f)
                close()
                moveTo(240f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -3.56f, 6.66f)
                lineTo(216f, 100.28f)
                verticalLineTo(120f)
                arcTo(104.11f, 104.11f, 0f, false, true, 112f, 224f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, -6.25f, -13f)
                lineTo(96f, 93.19f)
                verticalLineTo(76f)
                arcTo(60f, 60f, 0f, false, true, 213.21f, 57.86f)
                lineToRelative(23.23f, 15.48f)
                arcTo(8f, 8f, 0f, false, true, 240f, 80f)
                close()
                moveToRelative(-22.42f, 0f)
                lineTo(201.9f, 69.54f)
                arcToRelative(8f, 8f, 0f, false, true, -3.31f, -4.64f)
                arcTo(44f, 44f, 0f, false, false, 112f, 76f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -1.75f, 5f)
                lineTo(24.64f, 208f)
                horizontalLineTo(112f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, -88f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 3.56f, -6.66f)
                close()
            }
        }.build()
        return _Bird!!
    }

@Suppress("ObjectPropertyName")
private var _Bird: ImageVector? = null
