package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CastleTurret: ImageVector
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
                moveTo(200f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(84.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 5.86f, 14.14f)
                lineTo(52f, 109f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(109f)
                lineToRelative(10.14f, -10.14f)
                arcTo(19.86f, 19.86f, 0f, false, false, 220f, 84.69f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveTo(140f, 212f)
                horizontalLineTo(116f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(196f, 83f)
                lineTo(185.86f, 93.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 180f, 107.31f)
                verticalLineTo(212f)
                horizontalLineTo(164f)
                verticalLineTo(152f)
                arcToRelative(36f, 36f, 0f, false, false, -72f, 0f)
                verticalLineToRelative(60f)
                horizontalLineTo(76f)
                verticalLineTo(107.31f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -5.86f, -14.14f)
                lineTo(60f, 83f)
                verticalLineTo(44f)
                horizontalLineTo(88f)
                verticalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(32f)
                verticalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(28f)
                close()
            }
        }.build()
        return _CastleTurret!!
    }

@Suppress("ObjectPropertyName")
private var _CastleTurret: ImageVector? = null
