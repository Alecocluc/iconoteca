package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Trademark: ImageVector
    get() {
        if (_Trademark != null) {
            return _Trademark!!
        }
        _Trademark = ImageVector.Builder(
            name = "Trademark",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveTo(108f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(92f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(108f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 108f, 104f)
                close()
                moveToRelative(80f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(114.65f)
                lineToRelative(-21f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, 0f)
                lineToRelative(-21f, -24f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 7f, -2.63f)
                lineToRelative(25f, 28.56f)
                lineToRelative(25f, -28.56f)
                arcToRelative(4f, 4f, 0f, false, true, 7f, 2.63f)
                close()
            }
        }.build()
        return _Trademark!!
    }

@Suppress("ObjectPropertyName")
private var _Trademark: ImageVector? = null
