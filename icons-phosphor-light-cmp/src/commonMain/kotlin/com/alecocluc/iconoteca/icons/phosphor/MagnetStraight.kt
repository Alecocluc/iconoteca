package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MagnetStraight: ImageVector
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
                moveTo(200f, 42f)
                horizontalLineTo(160f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(88f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 96f, 42f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(86f, 86f, 0f, false, false, 86f, 86f)
                horizontalLineToRelative(0.65f)
                curveToRelative(47.06f, -0.35f, 85.35f, -39.38f, 85.35f, -87f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 200f, 42f)
                close()
                moveTo(160f, 54f)
                horizontalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(90f)
                horizontalLineTo(158f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 160f, 54f)
                close()
                moveTo(56f, 54f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(90f)
                horizontalLineTo(54f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 56f, 54f)
                close()
                moveToRelative(72.56f, 164f)
                horizontalLineTo(128f)
                arcToRelative(74f, 74f, 0f, false, true, -74f, -74f)
                verticalLineTo(102f)
                horizontalLineTo(98f)
                verticalLineToRelative(42f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                verticalLineTo(102f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(41f)
                curveTo(202f, 184.05f, 169.06f, 217.7f, 128.56f, 218f)
                close()
            }
        }.build()
        return _MagnetStraight!!
    }

@Suppress("ObjectPropertyName")
private var _MagnetStraight: ImageVector? = null
