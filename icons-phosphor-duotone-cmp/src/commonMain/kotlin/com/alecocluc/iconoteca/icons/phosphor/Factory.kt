package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Factory: ImageVector
    get() {
        if (_Factory != null) {
            return _Factory!!
        }
        _Factory = ImageVector.Builder(
            name = "Factory",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 136f)
                verticalLineToRelative(80f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                lineToRelative(64f, 48f)
                verticalLineTo(88f)
                lineToRelative(64f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(28f)
                arcTo(8f, 8f, 0f, false, true, 116f, 176f)
                close()
                moveToRelative(60f, -8f)
                horizontalLineTo(148f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(28f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(72f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(32f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, -6.4f)
                lineTo(96f, 120f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, -6.4f)
                lineToRelative(38.74f, 29.05f)
                lineTo(159.1f, 29.74f)
                arcTo(16.08f, 16.08f, 0f, false, true, 174.94f, 16f)
                horizontalLineToRelative(18.12f)
                arcTo(16.08f, 16.08f, 0f, false, true, 208.9f, 29.74f)
                lineToRelative(15f, 105.13f)
                reflectiveCurveToRelative(0.08f, 0.78f, 0.08f, 1.13f)
                verticalLineToRelative(72f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 248f, 216f)
                close()
                moveToRelative(-85.86f, -94.4f)
                lineToRelative(8.53f, 6.4f)
                horizontalLineToRelative(36.11f)
                lineTo(193.06f, 32f)
                horizontalLineTo(174.94f)
                close()
                moveTo(48f, 208f)
                horizontalLineTo(208f)
                verticalLineTo(144f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -4.8f, -1.6f)
                lineToRelative(-14.4f, -10.8f)
                lineToRelative(0f, 0f)
                lineTo(112f, 104f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -12.8f, 6.4f)
                lineTo(48f, 104f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
