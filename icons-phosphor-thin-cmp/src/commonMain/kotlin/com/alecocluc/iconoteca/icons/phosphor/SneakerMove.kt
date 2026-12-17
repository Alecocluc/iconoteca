package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SneakerMove: ImageVector
    get() {
        if (_SneakerMove != null) {
            return _SneakerMove!!
        }
        _SneakerMove = ImageVector.Builder(
            name = "SneakerMove",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 156f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(95.69f)
                arcToRelative(12f, 12f, 0f, false, false, -10.95f, -11.94f)
                curveToRelative(-26.11f, -2.11f, -43.77f, -19.41f, -45f, -44.07f)
                arcToRelative(12f, 12f, 0f, false, false, -3.49f, -7.91f)
                lineToRelative(-8.23f, -8.23f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -16.76f, -0.2f)
                lineToRelative(-0.07f, 0.07f)
                lineToRelative(-64f, 64.12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(107.27f, 104f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, 3.51f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-8f)
                arcTo(36f, 36f, 0f, false, false, 216f, 156f)
                close()
                moveToRelative(28f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(147.31f)
                arcToRelative(4f, 4f, 0f, false, true, -2.87f, -1.21f)
                lineTo(37.17f, 98.84f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.65f)
                lineToRelative(64f, -64.09f)
                arcToRelative(4f, 4f, 0f, false, true, 5.55f, 0.1f)
                lineToRelative(8.23f, 8.22f)
                arcToRelative(4f, 4f, 0f, false, true, 1.16f, 2.65f)
                curveToRelative(1.42f, 28.93f, 22f, 49.2f, 52.33f, 51.65f)
                arcToRelative(4f, 4f, 0f, false, true, 3.59f, 4f)
                verticalLineTo(116f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20.19f)
                arcToRelative(43.84f, 43.84f, 0f, false, false, 9.89f, 24f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(30.75f)
                arcTo(43.75f, 43.75f, 0f, false, false, 216f, 164f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                close()
                moveTo(64f, 180f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                close()
                moveToRelative(36f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(96f)
                arcTo(4f, 4f, 0f, false, true, 100f, 208f)
                close()
            }
        }.build()
        return _SneakerMove!!
    }

@Suppress("ObjectPropertyName")
private var _SneakerMove: ImageVector? = null
