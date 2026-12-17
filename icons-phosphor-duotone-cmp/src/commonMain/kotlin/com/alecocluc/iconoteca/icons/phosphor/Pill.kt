package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pill: ImageVector
    get() {
        if (_Pill != null) {
            return _Pill!!
        }
        _Pill = ImageVector.Builder(
            name = "Pill",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 160f)
                lineToRelative(-50.75f, 50.75f)
                arcToRelative(45.26f, 45.26f, 0f, false, true, -64f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(45.26f, 45.26f, 0f, false, true, 0f, -64f)
                lineTo(96f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.43f, 39.6f)
                arcToRelative(53.27f, 53.27f, 0f, false, false, -75.33f, 0f)
                lineTo(39.6f, 141.09f)
                arcToRelative(53.26f, 53.26f, 0f, false, false, 75.32f, 75.31f)
                lineTo(216.43f, 114.91f)
                arcTo(53.32f, 53.32f, 0f, false, false, 216.43f, 39.6f)
                close()
                moveTo(103.61f, 205.09f)
                horizontalLineToRelative(0f)
                arcToRelative(37.26f, 37.26f, 0f, false, true, -52.7f, -52.69f)
                lineTo(96f, 107.31f)
                lineTo(148.7f, 160f)
                close()
                moveTo(205.11f, 103.6f)
                lineTo(160f, 148.69f)
                lineTo(107.32f, 96f)
                lineToRelative(45.1f, -45.09f)
                arcToRelative(37.26f, 37.26f, 0f, false, true, 52.69f, 52.69f)
                close()
                moveTo(189.68f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, true, true, -11.31f, -11.32f)
                lineToRelative(24f, -24f)
                arcTo(8f, 8f, 0f, false, true, 189.68f, 82.34f)
                close()
            }
        }.build()
        return _Pill!!
    }

@Suppress("ObjectPropertyName")
private var _Pill: ImageVector? = null
