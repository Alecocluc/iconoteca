package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Rainbow: ImageVector
    get() {
        if (_Rainbow != null) {
            return _Rainbow!!
        }
        _Rainbow = ImageVector.Builder(
            name = "Rainbow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(168f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(168f)
                arcToRelative(52f, 52f, 0f, false, true, 104f, 0f)
                close()
                moveTo(128f, 84f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(168f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(168f)
                arcTo(84.09f, 84.09f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, -32f)
                arcTo(116.13f, 116.13f, 0f, false, false, 12f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(168f)
                arcToRelative(108f, 108f, 0f, false, true, 216f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(168f)
                arcTo(116.13f, 116.13f, 0f, false, false, 128f, 52f)
                close()
            }
        }.build()
        return _Rainbow!!
    }

@Suppress("ObjectPropertyName")
private var _Rainbow: ImageVector? = null
