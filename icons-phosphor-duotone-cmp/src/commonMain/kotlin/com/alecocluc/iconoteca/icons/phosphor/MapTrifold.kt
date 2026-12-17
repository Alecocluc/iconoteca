package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MapTrifold: ImageVector
    get() {
        if (_MapTrifold != null) {
            return _MapTrifold!!
        }
        _MapTrifold = ImageVector.Builder(
            name = "MapTrifold",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 72f)
                verticalLineTo(216f)
                lineTo(96f, 184f)
                verticalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.92f, 49.69f)
                arcToRelative(8f, 8f, 0f, false, false, -6.86f, -1.45f)
                lineTo(160.93f, 63.52f)
                lineTo(99.58f, 32.84f)
                arcToRelative(8f, 8f, 0f, false, false, -5.52f, -0.6f)
                lineToRelative(-64f, 16f)
                arcTo(8f, 8f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 9.94f, 7.76f)
                lineToRelative(61.13f, -15.28f)
                lineToRelative(61.35f, 30.68f)
                arcTo(8.15f, 8.15f, 0f, false, false, 160f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 1.94f, -0.24f)
                lineToRelative(64f, -16f)
                arcTo(8f, 8f, 0f, false, false, 232f, 200f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 228.92f, 49.69f)
                close()
                moveTo(104f, 52.94f)
                lineToRelative(48f, 24f)
                verticalLineTo(203.06f)
                lineToRelative(-48f, -24f)
                close()
                moveTo(40f, 62.25f)
                lineToRelative(48f, -12f)
                verticalLineToRelative(127.5f)
                lineToRelative(-48f, 12f)
                close()
                moveToRelative(176f, 131.5f)
                lineToRelative(-48f, 12f)
                verticalLineTo(78.25f)
                lineToRelative(48f, -12f)
                close()
            }
        }.build()
        return _MapTrifold!!
    }

@Suppress("ObjectPropertyName")
private var _MapTrifold: ImageVector? = null
