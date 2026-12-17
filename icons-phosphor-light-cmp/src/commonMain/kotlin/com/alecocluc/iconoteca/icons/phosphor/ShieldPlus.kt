package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldPlus: ImageVector
    get() {
        if (_ShieldPlus != null) {
            return _ShieldPlus!!
        }
        _ShieldPlus = ImageVector.Builder(
            name = "ShieldPlus",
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
                moveToRelative(2f, 72.79f)
                curveToRelative(0f, 80f, -67.84f, 106.59f, -81.44f, 111.1f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -1.12f, 0f)
                curveTo(113.84f, 221.38f, 46f, 194.79f, 46f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(166f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(134f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(26f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(26f)
                arcTo(6f, 6f, 0f, false, true, 166f, 128f)
                close()
            }
        }.build()
        return _ShieldPlus!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldPlus: ImageVector? = null
