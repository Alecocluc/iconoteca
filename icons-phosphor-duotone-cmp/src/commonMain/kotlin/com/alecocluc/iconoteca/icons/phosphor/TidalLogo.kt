package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TidalLogo: ImageVector
    get() {
        if (_TidalLogo != null) {
            return _TidalLogo!!
        }
        _TidalLogo = ImageVector.Builder(
            name = "TidalLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(48f, 56f)
                lineTo(88f, 96f)
                lineTo(48f, 136f)
                lineTo(8f, 96f)
                close()
                moveTo(88f, 96f)
                lineToRelative(40f, 40f)
                lineToRelative(40f, -40f)
                lineTo(128f, 56f)
                close()
                moveToRelative(40f, 120f)
                lineToRelative(40f, -40f)
                lineToRelative(-40f, -40f)
                lineTo(88f, 176f)
                close()
                moveTo(208f, 56f)
                lineTo(168f, 96f)
                lineToRelative(40f, 40f)
                lineToRelative(40f, -40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.66f, 90.34f)
                lineToRelative(-40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(168f, 84.69f)
                lineTo(133.66f, 50.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(88f, 84.69f)
                lineTo(53.66f, 50.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(88f, 107.31f)
                lineTo(116.69f, 136f)
                lineTo(82.34f, 170.34f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                lineTo(139.31f, 136f)
                lineTo(168f, 107.31f)
                lineToRelative(34.34f, 34.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 253.66f, 90.34f)
                close()
                moveTo(48f, 124.69f)
                lineTo(19.31f, 96f)
                lineTo(48f, 67.31f)
                lineTo(76.69f, 96f)
                close()
                moveToRelative(80f, 80f)
                lineTo(99.31f, 176f)
                lineTo(128f, 147.31f)
                lineTo(156.69f, 176f)
                close()
                moveToRelative(0f, -80f)
                lineTo(99.31f, 96f)
                lineTo(128f, 67.31f)
                lineTo(156.69f, 96f)
                close()
                moveToRelative(80f, 0f)
                lineTo(179.31f, 96f)
                lineTo(208f, 67.31f)
                lineTo(236.69f, 96f)
                close()
            }
        }.build()
        return _TidalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TidalLogo: ImageVector? = null
