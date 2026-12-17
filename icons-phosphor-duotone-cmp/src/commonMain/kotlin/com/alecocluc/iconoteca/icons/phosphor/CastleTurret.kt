package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CastleTurret: ImageVector
    get() {
        if (_CastleTurret != null) {
            return _CastleTurret!!
        }
        _CastleTurret = ImageVector.Builder(
            name = "CastleTurret",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                verticalLineTo(88f)
                lineToRelative(-16f, 16f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(152f)
                verticalLineTo(152f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(72f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(104f)
                lineTo(48f, 88f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 208f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineTo(56f)
                horizontalLineTo(152f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineTo(56f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 72f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(84.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 44.69f, 96f)
                lineTo(56f, 107.31f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(107.31f)
                lineTo(211.31f, 96f)
                arcTo(15.86f, 15.86f, 0f, false, false, 216f, 84.69f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveTo(144f, 216f)
                horizontalLineTo(112f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
                moveTo(200f, 84.69f)
                lineTo(188.69f, 96f)
                arcTo(15.86f, 15.86f, 0f, false, false, 184f, 107.31f)
                verticalLineTo(216f)
                horizontalLineTo(160f)
                verticalLineTo(152f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(64f)
                horizontalLineTo(72f)
                verticalLineTo(107.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 67.31f, 96f)
                lineTo(56f, 84.69f)
                verticalLineTo(40f)
                horizontalLineTo(72f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 88f, 72f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                horizontalLineToRelative(16f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _CastleTurret!!
    }

@Suppress("ObjectPropertyName")
private var _CastleTurret: ImageVector? = null
