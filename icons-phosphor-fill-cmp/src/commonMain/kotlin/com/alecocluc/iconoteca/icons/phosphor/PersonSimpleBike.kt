package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PersonSimpleBike: ImageVector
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
                moveTo(136f, 52f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 136f, 52f)
                close()
                moveTo(240f, 176f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 240f, 176f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 224f, 176f)
                close()
                moveToRelative(-24f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(155.31f)
                lineTo(125.66f, 74.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineTo(120f, 155.31f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineTo(99.31f, 112f)
                lineTo(120f, 91.31f)
                lineToRelative(26.34f, 26.35f)
                arcTo(8f, 8f, 0f, false, false, 152f, 120f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, false, 200f, 112f)
                close()
                moveTo(96f, 176f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 96f, 176f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 80f, 176f)
                close()
            }
        }.build()
        return _PersonSimpleBike!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleBike: ImageVector? = null
