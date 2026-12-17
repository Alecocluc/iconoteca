package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PersonSimpleBike: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 176f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 232f, 176f)
                close()
                moveTo(56f, 144f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 56f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 80f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 164f, 80f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 40f)
                close()
                moveToRelative(36f, 96f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 200f, 136f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 200f, 200f)
                close()
                moveTo(56f, 136f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 56f, 136f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 56f, 200f)
                close()
                moveToRelative(136f, -80f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -2.34f)
                lineTo(120f, 91.31f)
                lineTo(99.31f, 112f)
                lineToRelative(34.35f, 34.34f)
                arcTo(8f, 8f, 0f, false, true, 136f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(155.31f)
                lineTo(82.34f, 117.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(155.31f, 104f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _PersonSimpleBike!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleBike: ImageVector? = null
