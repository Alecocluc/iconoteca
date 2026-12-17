package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Anchor: ImageVector
    get() {
        if (_Anchor != null) {
            return _Anchor!!
        }
        _Anchor = ImageVector.Builder(
            name = "Anchor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 138f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, 42f)
                arcToRelative(45.86f, 45.86f, 0f, false, false, -34f, 15.08f)
                verticalLineTo(126f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(85.4f)
                arcToRelative(30f, 30f, 0f, true, false, -12f, 0f)
                verticalLineTo(114f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(75.08f)
                arcTo(45.86f, 45.86f, 0f, false, false, 88f, 186f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, -42f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, 54f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, -34f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, -54f)
                arcTo(6f, 6f, 0f, false, false, 216f, 138f)
                close()
                moveTo(110f, 56f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 110f, 56f)
                close()
            }
        }.build()
        return _Anchor!!
    }

@Suppress("ObjectPropertyName")
private var _Anchor: ImageVector? = null
