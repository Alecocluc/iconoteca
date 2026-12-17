package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bell: ImageVector
    get() {
        if (_Bell != null) {
            return _Bell!!
        }
        _Bell = ImageVector.Builder(
            name = "Bell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.07f, 176.94f)
                curveTo(214.41f, 167.2f, 206f, 139.73f, 206f, 104f)
                arcToRelative(78f, 78f, 0f, true, false, -156f, 0f)
                curveToRelative(0f, 35.74f, -8.42f, 63.2f, -14.08f, 72.94f)
                arcTo(14f, 14f, 0f, false, false, 48f, 198f)
                horizontalLineTo(90.48f)
                arcToRelative(38f, 38f, 0f, false, false, 75f, 0f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 12.06f, -21.06f)
                close()
                moveTo(128f, 218f)
                arcToRelative(26f, 26f, 0f, false, true, -25.29f, -20f)
                horizontalLineToRelative(50.58f)
                arcTo(26f, 26f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(81.71f, -33f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.7f, 1f)
                horizontalLineTo(48f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.7f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2f)
                curveTo(53.87f, 170f, 62f, 139.69f, 62f, 104f)
                arcToRelative(66f, 66f, 0f, true, true, 132f, 0f)
                curveToRelative(0f, 35.68f, 8.14f, 65.95f, 15.71f, 79f)
                arcTo(2f, 2f, 0f, false, true, 209.71f, 185f)
                close()
            }
        }.build()
        return _Bell!!
    }

@Suppress("ObjectPropertyName")
private var _Bell: ImageVector? = null
