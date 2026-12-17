package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MagnetStraight: ImageVector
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
                moveTo(200f, 36f)
                horizontalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 96f, 36f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(92f, 92f, 0f, false, false, 92f, 92f)
                horizontalLineToRelative(0.71f)
                curveToRelative(50.34f, -0.38f, 91.3f, -42.1f, 91.3f, -93f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(84f)
                horizontalLineTo(164f)
                verticalLineTo(60f)
                close()
                moveTo(92f, 60f)
                verticalLineTo(84f)
                horizontalLineTo(60f)
                verticalLineTo(60f)
                close()
                moveToRelative(36.52f, 152f)
                horizontalLineTo(128f)
                arcToRelative(68f, 68f, 0f, false, true, -68f, -68f)
                verticalLineTo(108f)
                horizontalLineTo(92f)
                verticalLineToRelative(36f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                verticalLineTo(108f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(35f)
                curveTo(196f, 180.77f, 165.73f, 211.72f, 128.52f, 212f)
                close()
            }
        }.build()
        return _MagnetStraight!!
    }

@Suppress("ObjectPropertyName")
private var _MagnetStraight: ImageVector? = null
