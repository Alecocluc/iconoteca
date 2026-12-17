package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BellSimpleRinging: ImageVector
    get() {
        if (_BellSimpleRinging != null) {
            return _BellSimpleRinging!!
        }
        _BellSimpleRinging = ImageVector.Builder(
            name = "BellSimpleRinging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 224f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 224f)
                close()
                moveTo(223.84f, 62.16f)
                arcToRelative(107.34f, 107.34f, 0f, false, false, -37.71f, -41.54f)
                arcToRelative(4f, 4f, 0f, true, false, -4.26f, 6.76f)
                arcToRelative(99.41f, 99.41f, 0f, false, true, 34.87f, 38.46f)
                arcTo(4f, 4f, 0f, false, false, 220.29f, 68f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 1.84f, -0.45f)
                arcTo(4f, 4f, 0f, false, false, 223.84f, 62.16f)
                close()
                moveTo(39.26f, 65.84f)
                arcTo(99.41f, 99.41f, 0f, false, true, 74.13f, 27.38f)
                arcToRelative(4f, 4f, 0f, false, false, -4.26f, -6.76f)
                arcTo(107.34f, 107.34f, 0f, false, false, 32.16f, 62.16f)
                arcToRelative(4f, 4f, 0f, false, false, 1.71f, 5.39f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 1.84f, 0.45f)
                arcTo(4f, 4f, 0f, false, false, 39.26f, 65.84f)
                close()
                moveTo(218.36f, 178f)
                arcTo(12f, 12f, 0f, false, true, 208f, 196f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 37.64f, 178f)
                curveTo(47.17f, 161.56f, 52f, 139.37f, 52f, 112f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                curveTo(204f, 139.36f, 208.83f, 161.55f, 218.36f, 178f)
                close()
                moveToRelative(-6.92f, 4f)
                curveTo(201.19f, 164.34f, 196f, 140.79f, 196f, 112f)
                arcToRelative(68f, 68f, 0f, false, false, -136f, 0f)
                curveToRelative(0f, 28.8f, -5.19f, 52.34f, -15.44f, 70f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 4f)
                arcTo(3.89f, 3.89f, 0f, false, false, 48f, 188f)
                horizontalLineTo(208f)
                arcToRelative(3.89f, 3.89f, 0f, false, false, 3.43f, -2f)
                arcTo(4f, 4f, 0f, false, false, 211.44f, 182f)
                close()
            }
        }.build()
        return _BellSimpleRinging!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleRinging: ImageVector? = null
