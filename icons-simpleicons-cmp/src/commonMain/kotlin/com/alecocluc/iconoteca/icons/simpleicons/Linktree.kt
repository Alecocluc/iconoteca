package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Linktree: ImageVector
    get() {
        if (_Linktree != null) {
            return _Linktree!!
        }
        _Linktree = ImageVector.Builder(
            name = "Linktree",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.73635f, 5.85251f)
                lineToRelative(4.00467f, -4.11665f)
                lineToRelative(2.3248f, 2.3808f)
                lineToRelative(-4.20064f, 4.00466f)
                horizontalLineToRelative(5.9085f)
                verticalLineToRelative(3.30473f)
                horizontalLineToRelative(-5.9365f)
                lineToRelative(4.22865f, 4.10766f)
                lineToRelative(-2.3248f, 2.3338f)
                lineTo(12.0005f, 12.099f)
                lineToRelative(-5.74052f, 5.76852f)
                lineToRelative(-2.3248f, -2.3248f)
                lineToRelative(4.22864f, -4.10766f)
                horizontalLineToRelative(-5.9375f)
                verticalLineTo(8.12132f)
                horizontalLineToRelative(5.9085f)
                lineTo(3.93417f, 4.11666f)
                lineToRelative(2.3248f, -2.3808f)
                lineToRelative(4.00468f, 4.11665f)
                verticalLineTo(0f)
                horizontalLineToRelative(3.4727f)
                close()
                moveToRelative(-3.4727f, 10.30614f)
                horizontalLineToRelative(3.4727f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.4727f)
                close()
            }
        }.build()
        return _Linktree!!
    }

@Suppress("ObjectPropertyName")
private var _Linktree: ImageVector? = null
