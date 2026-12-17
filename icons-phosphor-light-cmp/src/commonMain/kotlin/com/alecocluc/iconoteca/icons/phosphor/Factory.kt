package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Factory: ImageVector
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
                moveTo(114f, 176f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(28f)
                arcTo(6f, 6f, 0f, false, true, 114f, 176f)
                close()
                moveToRelative(62f, -6f)
                horizontalLineTo(148f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(28f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(70f, 46f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(34f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 9.6f, -4.8f)
                lineTo(98f, 124f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 9.6f, -4.8f)
                lineTo(149f, 114.28f)
                lineToRelative(12f, -84.26f)
                arcToRelative(14.07f, 14.07f, 0f, false, true, 13.86f, -12f)
                horizontalLineToRelative(18.12f)
                arcToRelative(14.07f, 14.07f, 0f, false, true, 13.86f, 12f)
                lineToRelative(15f, 105.13f)
                reflectiveCurveToRelative(0.06f, 0.59f, 0.06f, 0.85f)
                verticalLineToRelative(74f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 246f, 216f)
                close()
                moveToRelative(-86f, -93.51f)
                lineTo(170f, 130f)
                horizontalLineToRelative(39.08f)
                lineTo(195f, 31.72f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -1.72f)
                horizontalLineTo(174.94f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 1.72f)
                close()
                moveTo(46f, 210f)
                horizontalLineTo(210f)
                verticalLineTo(142f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, -3.6f, -1.2f)
                lineTo(150f, 130f)
                lineToRelative(0f, 0f)
                lineTo(110f, 100f)
                verticalLineToRelative(36f)
                arcToRelative(6f, 6f, 0f, false, true, -9.6f, 4.8f)
                lineTo(46f, 100f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
