package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldCheck: ImageVector
    get() {
        if (_ShieldCheck != null) {
            return _ShieldCheck!!
        }
        _ShieldCheck = ImageVector.Builder(
            name = "ShieldCheck",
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
                moveToRelative(2f, 72.79f)
                curveToRelative(0f, 80f, -67.84f, 106.59f, -81.44f, 111.1f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -1.12f, 0f)
                curveTo(113.84f, 221.38f, 46f, 194.79f, 46f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-37.76f, -15f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-56f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(112f, 151.51f)
                lineToRelative(51.76f, -51.75f)
                arcTo(6f, 6f, 0f, false, true, 172.24f, 99.76f)
                close()
            }
        }.build()
        return _ShieldCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheck: ImageVector? = null
