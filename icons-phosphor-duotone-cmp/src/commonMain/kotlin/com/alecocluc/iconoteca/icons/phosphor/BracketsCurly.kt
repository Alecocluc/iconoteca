package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BracketsCurly: ImageVector
    get() {
        if (_BracketsCurly != null) {
            return _BracketsCurly!!
        }
        _BracketsCurly = ImageVector.Builder(
            name = "BracketsCurly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                curveToRelative(-64f, 0f, 0f, 88f, -64f, 88f)
                horizontalLineTo(80f)
                curveToRelative(-64f, 0f, 0f, -88f, -64f, -88f)
                curveToRelative(64f, 0f, 0f, -88f, 64f, -88f)
                horizontalLineToRelative(96f)
                curveTo(240f, 40f, 176f, 128f, 240f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.18f, 128f)
                arcToRelative(29.78f, 29.78f, 0f, false, true, 8f, 10.26f)
                curveToRelative(4.8f, 9.9f, 4.8f, 22f, 4.8f, 33.74f)
                curveToRelative(0f, 24.31f, 1f, 36f, 24f, 36f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                curveToRelative(-17.48f, 0f, -29.32f, -6.14f, -35.2f, -18.26f)
                curveToRelative(-4.8f, -9.9f, -4.8f, -22f, -4.8f, -33.74f)
                curveToRelative(0f, -24.31f, -1f, -36f, -24f, -36f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                curveToRelative(23f, 0f, 24f, -11.69f, 24f, -36f)
                curveToRelative(0f, -11.72f, 0f, -23.84f, 4.8f, -33.74f)
                curveTo(50.68f, 38.14f, 62.52f, 32f, 80f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                curveTo(57f, 48f, 56f, 59.69f, 56f, 84f)
                curveToRelative(0f, 11.72f, 0f, 23.84f, -4.8f, 33.74f)
                arcTo(29.78f, 29.78f, 0f, false, true, 43.18f, 128f)
                close()
                moveTo(240f, 120f)
                curveToRelative(-23f, 0f, -24f, -11.69f, -24f, -36f)
                curveToRelative(0f, -11.72f, 0f, -23.84f, -4.8f, -33.74f)
                curveTo(205.32f, 38.14f, 193.48f, 32f, 176f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                curveToRelative(23f, 0f, 24f, 11.69f, 24f, 36f)
                curveToRelative(0f, 11.72f, 0f, 23.84f, 4.8f, 33.74f)
                arcToRelative(29.78f, 29.78f, 0f, false, false, 8f, 10.26f)
                arcToRelative(29.78f, 29.78f, 0f, false, false, -8f, 10.26f)
                curveToRelative(-4.8f, 9.9f, -4.8f, 22f, -4.8f, 33.74f)
                curveToRelative(0f, 24.31f, -1f, 36f, -24f, 36f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                curveToRelative(17.48f, 0f, 29.32f, -6.14f, 35.2f, -18.26f)
                curveToRelative(4.8f, -9.9f, 4.8f, -22f, 4.8f, -33.74f)
                curveToRelative(0f, -24.31f, 1f, -36f, 24f, -36f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _BracketsCurly!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsCurly: ImageVector? = null
