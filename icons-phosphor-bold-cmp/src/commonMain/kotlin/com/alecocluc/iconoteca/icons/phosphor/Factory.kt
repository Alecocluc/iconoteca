package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Factory: ImageVector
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
            ) {
                moveTo(120f, 176f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(28f)
                arcTo(12f, 12f, 0f, false, true, 120f, 176f)
                close()
                moveToRelative(56f, -12f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(76f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(28f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 19.2f, -9.6f)
                lineTo(92f, 112f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 19.2f, -9.6f)
                lineToRelative(33.33f, 25f)
                lineToRelative(10.61f, -74.23f)
                arcTo(20.1f, 20.1f, 0f, false, true, 174.94f, 12f)
                horizontalLineToRelative(18.12f)
                arcToRelative(20.1f, 20.1f, 0f, false, true, 19.8f, 17.17f)
                lineToRelative(15f, 105.13f)
                curveToRelative(0f, 0.1f, 0.12f, 1.34f, 0.12f, 1.7f)
                verticalLineToRelative(68f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 252f, 216f)
                close()
                moveToRelative(-85.57f, -96.17f)
                lineTo(172f, 124f)
                horizontalLineToRelative(30.16f)
                lineTo(189.59f, 36f)
                horizontalLineTo(178.41f)
                close()
                moveTo(52f, 204f)
                horizontalLineTo(204f)
                verticalLineTo(148f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, -7.2f, -2.4f)
                lineToRelative(-14.38f, -10.78f)
                lineToRelative(-0.06f, 0f)
                lineTo(116f, 112f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -19.2f, 9.6f)
                lineTo(52f, 112f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
