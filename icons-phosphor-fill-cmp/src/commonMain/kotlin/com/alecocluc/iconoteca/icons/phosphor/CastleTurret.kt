package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CastleTurret: ImageVector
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
            ) {
                moveTo(200f, 24f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineTo(56f)
                horizontalLineTo(148f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineTo(56f)
                horizontalLineTo(80f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 64f, 24f)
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
                moveTo(152f, 216f)
                horizontalLineTo(104f)
                verticalLineTo(152f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                close()
            }
        }.build()
        return _CastleTurret!!
    }

@Suppress("ObjectPropertyName")
private var _CastleTurret: ImageVector? = null
