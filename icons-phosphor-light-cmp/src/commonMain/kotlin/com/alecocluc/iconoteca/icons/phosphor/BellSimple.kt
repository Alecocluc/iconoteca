package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BellSimple: ImageVector
    get() {
        if (_BellSimple != null) {
            return _BellSimple!!
        }
        _BellSimple = ImageVector.Builder(
            name = "BellSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 224f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 224f)
                close()
                moveToRelative(54.11f, -33f)
                arcToRelative(13.83f, 13.83f, 0f, false, true, -12.1f, 7f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -12.06f, -21.06f)
                curveTo(41.59f, 167.2f, 50f, 139.74f, 50f, 104f)
                arcToRelative(78f, 78f, 0f, true, true, 156f, 0f)
                curveToRelative(0f, 35.73f, 8.42f, 63.2f, 14.08f, 72.94f)
                arcTo(13.9f, 13.9f, 0f, false, true, 220.11f, 191f)
                close()
                moveToRelative(-10.41f, -8f)
                curveTo(202.13f, 170f, 194f, 139.68f, 194f, 104f)
                arcToRelative(66f, 66f, 0f, true, false, -132f, 0f)
                curveToRelative(0f, 35.69f, -8.14f, 66f, -15.71f, 79f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.7f, 1f)
                horizontalLineTo(208f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.7f, -1f)
                arcTo(2f, 2f, 0f, false, false, 209.7f, 183f)
                close()
            }
        }.build()
        return _BellSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimple: ImageVector? = null
