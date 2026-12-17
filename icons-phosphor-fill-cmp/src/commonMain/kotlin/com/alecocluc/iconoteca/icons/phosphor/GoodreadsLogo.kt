package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GoodreadsLogo: ImageVector
    get() {
        if (_GoodreadsLogo != null) {
            return _GoodreadsLogo!!
        }
        _GoodreadsLogo = ImageVector.Builder(
            name = "GoodreadsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                close()
                moveToRelative(72f, 24f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveTo(176f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(4.26f)
                arcTo(48f, 48f, 0f, false, false, 80f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(48f, 48f, 0f, false, false, 80f, 35.74f)
                verticalLineTo(160f)
                arcToRelative(32f, 32f, 0f, false, true, -57.6f, 19.2f)
                arcToRelative(8f, 8f, 0f, true, false, -12.8f, 9.6f)
                arcTo(48f, 48f, 0f, false, false, 176f, 160f)
                close()
            }
        }.build()
        return _GoodreadsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoodreadsLogo: ImageVector? = null
