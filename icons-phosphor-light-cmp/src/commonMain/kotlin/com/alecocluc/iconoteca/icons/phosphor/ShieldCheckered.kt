package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldCheckered: ImageVector
    get() {
        if (_ShieldCheckered != null) {
            return _ShieldCheckered!!
        }
        _ShieldCheckered = ImageVector.Builder(
            name = "ShieldCheckered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 42f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 88.25f, 74.68f, 117.52f, 89.65f, 122.49f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, 8.7f, 0f)
                curveToRelative(15f, -5f, 89.65f, -34.24f, 89.65f, -122.49f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 208f, 42f)
                close()
                moveToRelative(2f, 14f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 2.46f, -0.07f, 4.86f, -0.19f, 7.21f)
                horizontalLineTo(134f)
                verticalLineTo(54f)
                horizontalLineToRelative(74f)
                arcTo(2f, 2f, 0f, false, true, 210f, 56f)
                close()
                moveTo(46f, 56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(74f)
                verticalLineToRelative(68f)
                horizontalLineTo(46.19f)
                curveToRelative(-0.12f, -2.35f, -0.19f, -4.75f, -0.19f, -7.21f)
                close()
                moveToRelative(1.4f, 78f)
                horizontalLineTo(122f)
                verticalLineToRelative(89.9f)
                curveTo(103.17f, 216.44f, 56.08f, 192.18f, 47.4f, 134f)
                close()
                moveTo(134f, 223.9f)
                verticalLineTo(134f)
                horizontalLineToRelative(74.6f)
                curveTo(199.92f, 192.17f, 152.83f, 216.44f, 134f, 223.9f)
                close()
            }
        }.build()
        return _ShieldCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckered: ImageVector? = null
