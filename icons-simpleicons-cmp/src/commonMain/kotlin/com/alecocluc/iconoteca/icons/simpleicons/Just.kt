package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Just: ImageVector
    get() {
        if (_Just != null) {
            return _Just!!
        }
        _Just = ImageVector.Builder(
            name = "Just",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                moveToRelative(0f, 2.35f)
                arcToRelative(3.25f, 3.35f, 0f, false, true, 3.25f, 3.35f)
                arcTo(3.25f, 3.35f, 0f, false, true, 12f, 9.05f)
                arcTo(3.25f, 3.35f, 0f, false, true, 8.75f, 5.7f)
                arcTo(3.25f, 3.35f, 0f, false, true, 12f, 2.35f)
                moveToRelative(0f, 12.6f)
                arcToRelative(3.25f, 3.35f, 0f, false, true, 3.25f, 3.35f)
                arcTo(3.25f, 3.35f, 0f, false, true, 12f, 21.65f)
                arcToRelative(3.25f, 3.35f, 0f, false, true, -3.25f, -3.35f)
                arcTo(3.25f, 3.35f, 0f, false, true, 12f, 14.95f)
            }
        }.build()
        return _Just!!
    }

@Suppress("ObjectPropertyName")
private var _Just: ImageVector? = null
