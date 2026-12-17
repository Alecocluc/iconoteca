package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Octagon: ImageVector
    get() {
        if (_Octagon != null) {
            return _Octagon!!
        }
        _Octagon = ImageVector.Builder(
            name = "Octagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.49f, 83.06f)
                lineTo(172.94f, 31.51f)
                arcTo(12f, 12f, 0f, false, false, 164.45f, 28f)
                horizontalLineTo(91.55f)
                arcToRelative(12f, 12f, 0f, false, false, -8.49f, 3.51f)
                lineTo(31.51f, 83.06f)
                arcTo(12f, 12f, 0f, false, false, 28f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(12f, 12f, 0f, false, false, 3.51f, 8.49f)
                lineToRelative(51.55f, 51.55f)
                arcTo(12f, 12f, 0f, false, false, 91.55f, 228f)
                horizontalLineToRelative(72.9f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.51f)
                lineToRelative(51.55f, -51.55f)
                arcToRelative(12f, 12f, 0f, false, false, 3.51f, -8.49f)
                verticalLineTo(91.55f)
                arcTo(12f, 12f, 0f, false, false, 224.49f, 83.06f)
                close()
                moveTo(220f, 164.45f)
                arcToRelative(4f, 4f, 0f, false, true, -1.17f, 2.83f)
                lineToRelative(-51.55f, 51.55f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, 1.17f)
                horizontalLineTo(91.55f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, -1.17f)
                lineTo(37.17f, 167.28f)
                arcTo(4f, 4f, 0f, false, true, 36f, 164.45f)
                verticalLineTo(91.55f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.83f)
                lineTo(88.72f, 37.17f)
                arcTo(4f, 4f, 0f, false, true, 91.55f, 36f)
                horizontalLineToRelative(72.9f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineToRelative(51.55f, 51.55f)
                arcTo(4f, 4f, 0f, false, true, 220f, 91.55f)
                close()
            }
        }.build()
        return _Octagon!!
    }

@Suppress("ObjectPropertyName")
private var _Octagon: ImageVector? = null
