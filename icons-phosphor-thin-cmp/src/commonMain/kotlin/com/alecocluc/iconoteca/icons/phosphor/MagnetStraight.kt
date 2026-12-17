package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MagnetStraight: ImageVector
    get() {
        if (_MagnetStraight != null) {
            return _MagnetStraight!!
        }
        _MagnetStraight = ImageVector.Builder(
            name = "MagnetStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 44f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 96f, 44f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(84f, 84f, 0f, false, false, 84f, 84f)
                horizontalLineToRelative(0.64f)
                curveToRelative(46f, -0.34f, 83.36f, -38.47f, 83.36f, -85f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 200f, 44f)
                close()
                moveToRelative(-40f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(92f)
                horizontalLineTo(156f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 160f, 52f)
                close()
                moveTo(56f, 52f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(92f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 56f, 52f)
                close()
                moveToRelative(72.58f, 168f)
                horizontalLineTo(128f)
                arcToRelative(76f, 76f, 0f, false, true, -76f, -76f)
                verticalLineTo(100f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(44f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                verticalLineTo(100f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(43f)
                curveTo(204f, 185.15f, 170.17f, 219.69f, 128.58f, 220f)
                close()
            }
        }.build()
        return _MagnetStraight!!
    }

@Suppress("ObjectPropertyName")
private var _MagnetStraight: ImageVector? = null
