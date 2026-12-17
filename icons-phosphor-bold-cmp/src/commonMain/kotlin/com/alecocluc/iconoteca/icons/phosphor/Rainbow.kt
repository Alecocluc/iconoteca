package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Rainbow: ImageVector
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
                moveTo(256f, 172f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(104f, 104f, 0f, false, false, -208f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(128f, 128f, 0f, false, true, 256f, 0f)
                close()
                moveTo(128f, 140f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcTo(36f, 36f, 0f, false, false, 128f, 140f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(60f, 60f, 0f, false, true, 120f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcTo(84.09f, 84.09f, 0f, false, false, 128f, 92f)
                close()
            }
        }.build()
        return _Rainbow!!
    }

@Suppress("ObjectPropertyName")
private var _Rainbow: ImageVector? = null
