package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldWarning: ImageVector
    get() {
        if (_ShieldWarning != null) {
            return _ShieldWarning!!
        }
        _ShieldWarning = ImageVector.Builder(
            name = "ShieldWarning",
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
                arcToRelative(1.57f, 1.57f, 0f, false, true, -1.13f, 0f)
                curveTo(113.84f, 221.38f, 46f, 194.8f, 46f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(122f, 136f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(16f, 36f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 172f)
                close()
            }
        }.build()
        return _ShieldWarning!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWarning: ImageVector? = null
