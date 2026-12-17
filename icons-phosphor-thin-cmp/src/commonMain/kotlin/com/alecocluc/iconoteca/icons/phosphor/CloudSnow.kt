package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudSnow: ImageVector
    get() {
        if (_CloudSnow != null) {
            return _CloudSnow!!
        }
        _CloudSnow = ImageVector.Builder(
            name = "CloudSnow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 196f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 84f, 196f)
                close()
                moveToRelative(32f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 116f, 204f)
                close()
                moveToRelative(48f, -16f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 188f)
                close()
                moveTo(68f, 228f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 68f, 228f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 156f, 228f)
                close()
                moveTo(228f, 92f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, 72f)
                horizontalLineTo(76f)
                arcTo(48f, 48f, 0f, true, true, 87.51f, 69.39f)
                arcTo(72.08f, 72.08f, 0f, false, true, 228f, 92f)
                close()
                moveToRelative(-8f, 0f)
                arcTo(64.06f, 64.06f, 0f, false, false, 92f, 88.23f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, -0.46f)
                arcToRelative(71.63f, 71.63f, 0f, false, true, 1.42f, -10.65f)
                arcTo(40f, 40f, 0f, true, false, 76f, 156f)
                horizontalLineToRelative(80f)
                arcTo(64.07f, 64.07f, 0f, false, false, 220f, 92f)
                close()
            }
        }.build()
        return _CloudSnow!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSnow: ImageVector? = null
