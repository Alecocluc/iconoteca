package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Mountains: ImageVector
    get() {
        if (_Mountains != null) {
            return _Mountains!!
        }
        _Mountains = ImageVector.Builder(
            name = "Mountains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 76f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 164f, 76f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 164f, 36f)
                close()
                moveToRelative(87.44f, 162f)
                lineToRelative(-54.56f, -92.08f)
                arcTo(11.91f, 11.91f, 0f, false, false, 186.55f, 100f)
                horizontalLineToRelative(0f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, -10.32f, 5.88f)
                lineToRelative(-29.61f, 50f)
                lineTo(98.34f, 73.91f)
                arcToRelative(12f, 12f, 0f, false, false, -20.68f, 0f)
                lineTo(4.55f, 198f)
                arcTo(4f, 4f, 0f, false, false, 8f, 204f)
                horizontalLineTo(248f)
                arcToRelative(4f, 4f, 0f, false, false, 3.44f, -6f)
                close()
                moveTo(84.55f, 78f)
                arcToRelative(4f, 4f, 0f, false, true, 6.9f, 0f)
                lineToRelative(27.12f, 46f)
                horizontalLineTo(57.43f)
                close()
                moveTo(15f, 196f)
                lineToRelative(37.71f, -64f)
                horizontalLineToRelative(70.58f)
                lineTo(161f, 196f)
                close()
                moveToRelative(155.29f, 0f)
                lineToRelative(-19f, -32.29f)
                lineTo(183.11f, 110f)
                arcToRelative(4f, 4f, 0f, false, true, 6.88f, 0f)
                lineToRelative(51f, 86f)
                close()
            }
        }.build()
        return _Mountains!!
    }

@Suppress("ObjectPropertyName")
private var _Mountains: ImageVector? = null
