package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Ladder: ImageVector
    get() {
        if (_Ladder != null) {
            return _Ladder!!
        }
        _Ladder = ImageVector.Builder(
            name = "Ladder",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215.52f, 213.26f)
                lineTo(164.51f, 73f)
                lineToRelative(9.09f, -25f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(4.58f)
                lineTo(32.48f, 213.26f)
                arcToRelative(8f, 8f, 0f, false, false, 4.79f, 10.26f)
                arcTo(8.14f, 8.14f, 0f, false, false, 40f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.52f, -5.27f)
                lineTo(57.24f, 192f)
                horizontalLineToRelative(47f)
                lineToRelative(-7.74f, 21.26f)
                arcToRelative(8f, 8f, 0f, false, false, 4.79f, 10.26f)
                arcTo(8.14f, 8.14f, 0f, false, false, 104f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.52f, -5.27f)
                lineTo(130f, 168f)
                horizontalLineTo(182f)
                lineToRelative(18.45f, 50.73f)
                arcTo(8f, 8f, 0f, false, false, 208f, 224f)
                arcToRelative(8.14f, 8.14f, 0f, false, false, 2.73f, -0.48f)
                arcTo(8f, 8f, 0f, false, false, 215.52f, 213.26f)
                close()
                moveTo(108.36f, 64f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(2.91f, 96f)
                horizontalLineToRelative(-32f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(14.55f, -40f)
                horizontalLineToRelative(-32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(10f, 32f)
                lineTo(156f, 96.41f)
                lineTo(176.21f, 152f)
                close()
            }
        }.build()
        return _Ladder!!
    }

@Suppress("ObjectPropertyName")
private var _Ladder: ImageVector? = null
