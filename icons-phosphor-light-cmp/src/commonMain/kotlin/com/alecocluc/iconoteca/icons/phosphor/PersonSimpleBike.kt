package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PersonSimpleBike: ImageVector
    get() {
        if (_PersonSimpleBike != null) {
            return _PersonSimpleBike!!
        }
        _PersonSimpleBike = ImageVector.Builder(
            name = "PersonSimpleBike",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 78f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, -26f)
                arcTo(26f, 26f, 0f, false, false, 164f, 78f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, 14f)
                arcTo(14f, 14f, 0f, false, true, 164f, 38f)
                close()
                moveToRelative(36f, 100f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 200f, 138f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 200f, 202f)
                close()
                moveTo(56f, 138f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 56f, 138f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 56f, 202f)
                close()
                moveToRelative(136f, -84f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, -1.76f)
                lineTo(120f, 88.49f)
                lineTo(96.49f, 112f)
                lineToRelative(35.75f, 35.76f)
                arcTo(6f, 6f, 0f, false, true, 134f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(154.49f)
                lineTo(83.76f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(154.49f, 106f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
            }
        }.build()
        return _PersonSimpleBike!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleBike: ImageVector? = null
