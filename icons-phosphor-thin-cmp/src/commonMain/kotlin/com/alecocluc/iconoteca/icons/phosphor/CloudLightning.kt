package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudLightning: ImageVector
    get() {
        if (_CloudLightning != null) {
            return _CloudLightning!!
        }
        _CloudLightning = ImageVector.Builder(
            name = "CloudLightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 20f)
                arcTo(72.19f, 72.19f, 0f, false, false, 87.51f, 69.39f)
                arcTo(48f, 48f, 0f, true, false, 76f, 164f)
                horizontalLineToRelative(44.94f)
                lineToRelative(-20.37f, 33.94f)
                arcTo(4f, 4f, 0f, false, false, 104f, 204f)
                horizontalLineToRelative(32.94f)
                lineToRelative(-20.37f, 33.94f)
                arcToRelative(4f, 4f, 0f, false, false, 6.86f, 4.12f)
                lineToRelative(24f, -40f)
                arcTo(4f, 4f, 0f, false, false, 144f, 196f)
                horizontalLineTo(111.06f)
                lineToRelative(19.2f, -32f)
                horizontalLineTo(156f)
                arcToRelative(72f, 72f, 0f, false, false, 0f, -144f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(76f)
                arcToRelative(40f, 40f, 0f, true, true, 9.43f, -78.88f)
                arcTo(71.63f, 71.63f, 0f, false, false, 84f, 87.77f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0.46f)
                arcTo(64.06f, 64.06f, 0f, true, true, 156f, 156f)
                close()
            }
        }.build()
        return _CloudLightning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLightning: ImageVector? = null
