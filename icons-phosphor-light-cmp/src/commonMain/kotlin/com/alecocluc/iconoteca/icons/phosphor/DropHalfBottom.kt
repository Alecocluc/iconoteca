package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DropHalfBottom: ImageVector
    get() {
        if (_DropHalfBottom != null) {
            return _DropHalfBottom!!
        }
        _DropHalfBottom = ImageVector.Builder(
            name = "DropHalfBottom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.53f, 49.06f)
                arcToRelative(251.42f, 251.42f, 0f, false, false, -41.09f, -38f)
                arcToRelative(6f, 6f, 0f, false, false, -6.88f, 0f)
                arcToRelative(251.42f, 251.42f, 0f, false, false, -41.09f, 38f)
                curveTo(56.34f, 80.26f, 42f, 113.09f, 42f, 144f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                curveTo(214f, 113.09f, 199.66f, 80.26f, 172.53f, 49.06f)
                close()
                moveTo(188.88f, 186f)
                horizontalLineTo(67.12f)
                arcToRelative(74.05f, 74.05f, 0f, false, true, -9.78f, -20f)
                horizontalLineTo(198.66f)
                arcTo(74.05f, 74.05f, 0f, false, true, 188.88f, 186f)
                close()
                moveTo(54.69f, 154f)
                arcTo(75f, 75f, 0f, false, true, 54f, 144f)
                arcToRelative(92.09f, 92.09f, 0f, false, true, 0.56f, -10f)
                horizontalLineTo(201.44f)
                arcToRelative(92.09f, 92.09f, 0f, false, true, 0.56f, 10f)
                arcToRelative(75f, 75f, 0f, false, true, -0.69f, 10f)
                close()
                moveTo(128f, 23.49f)
                curveToRelative(13.13f, 10.12f, 59.83f, 49.06f, 71.39f, 98.51f)
                horizontalLineTo(56.61f)
                curveTo(68.17f, 72.55f, 114.87f, 33.61f, 128f, 23.49f)
                close()
                moveTo(77.48f, 198f)
                horizontalLineToRelative(101f)
                arcToRelative(73.81f, 73.81f, 0f, false, true, -101f, 0f)
                close()
            }
        }.build()
        return _DropHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalfBottom: ImageVector? = null
