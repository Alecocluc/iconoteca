package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarEmphasis32: ImageVector
    get() {
        if (_StarEmphasis32 != null) {
            return _StarEmphasis32!!
        }
        _StarEmphasis32 = ImageVector.Builder(
            name = "StarEmphasis32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.35f, 3.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-3.2f, 6.52f)
                lineToRelative(-7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.83f, 2.55f)
                lineToRelative(5.2f, 5.1f)
                lineToRelative(-1.23f, 7.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.18f, 1.58f)
                lineToRelative(6.4f, -3.38f)
                lineToRelative(6.4f, 3.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.18f, -1.58f)
                lineToRelative(-1.22f, -7.18f)
                lineToRelative(5.2f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.84f, -2.55f)
                lineToRelative(-7.17f, -1.05f)
                lineToRelative(-3.2f, -6.52f)
                close()
                moveTo(2.29f, 5.16f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(23f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineToRelative(-3f, 3f)
                close()
                moveToRelative(-23f, 16.42f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                close()
                moveToRelative(23f, -4.42f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
            }
        }.build()
        return _StarEmphasis32!!
    }

@Suppress("ObjectPropertyName")
private var _StarEmphasis32: ImageVector? = null
