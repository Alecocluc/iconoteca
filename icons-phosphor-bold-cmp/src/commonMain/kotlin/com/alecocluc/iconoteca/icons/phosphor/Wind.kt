package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Wind: ImageVector
    get() {
        if (_Wind != null) {
            return _Wind!!
        }
        _Wind = ImageVector.Builder(
            name = "Wind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                arcToRelative(15.07f, 15.07f, 0f, false, false, -10.26f, 4.45f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -16.9f)
                arcTo(39.34f, 39.34f, 0f, false, true, 120f, 32f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
                moveTo(208f, 68f)
                arcToRelative(39.34f, 39.34f, 0f, false, false, -27.3f, 11.55f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 16.9f)
                arcTo(15.07f, 15.07f, 0f, false, true, 208f, 92f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(208f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                close()
                moveToRelative(-56f, 84f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                arcToRelative(15.11f, 15.11f, 0f, false, true, -10.27f, -4.45f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 16.9f)
                arcTo(39.34f, 39.34f, 0f, false, false, 152f, 224f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                close()
            }
        }.build()
        return _Wind!!
    }

@Suppress("ObjectPropertyName")
private var _Wind: ImageVector? = null
