package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldChevron: ImageVector
    get() {
        if (_ShieldChevron != null) {
            return _ShieldChevron!!
        }
        _ShieldChevron = ImageVector.Builder(
            name = "ShieldChevron",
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
                curveToRelative(0f, 88.24f, 74.68f, 117.52f, 89.65f, 122.49f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, 8.7f, 0f)
                curveToRelative(15f, -5f, 89.65f, -34.25f, 89.65f, -122.49f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 208f, 42f)
                close()
                moveTo(128.56f, 225.89f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -1.12f, 0f)
                curveToRelative(-9.46f, -3.14f, -45.14f, -17f, -66f, -52f)
                lineTo(128f, 127.32f)
                lineToRelative(66.56f, 46.59f)
                curveTo(173.7f, 208.93f, 138f, 222.75f, 128.56f, 225.89f)
                close()
                moveTo(210f, 114.79f)
                curveToRelative(0f, 19f, -3.83f, 35f, -9.85f, 48.39f)
                lineToRelative(-68.71f, -48.1f)
                arcToRelative(6f, 6f, 0f, false, false, -6.88f, 0f)
                lineToRelative(-68.71f, 48.1f)
                curveToRelative(-6f, -13.4f, -9.85f, -29.38f, -9.85f, -48.39f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _ShieldChevron!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldChevron: ImageVector? = null
