package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PhosphorLogo: ImageVector
    get() {
        if (_PhosphorLogo != null) {
            return _PhosphorLogo!!
        }
        _PhosphorLogo = ImageVector.Builder(
            name = "PhosphorLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 28f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(160f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, 76f, 76f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(164f)
                horizontalLineToRelative(4f)
                arcToRelative(68f, 68f, 0f, false, false, 0f, -136f)
                close()
                moveTo(68f, 47.27f)
                lineTo(129.16f, 156f)
                horizontalLineTo(68f)
                close()
                moveToRelative(64f, 97.46f)
                lineTo(70.84f, 36f)
                horizontalLineTo(132f)
                close()
                moveTo(68.13f, 164f)
                horizontalLineTo(132f)
                verticalLineToRelative(63.88f)
                arcTo(68.1f, 68.1f, 0f, false, true, 68.13f, 164f)
                close()
                moveTo(144f, 156f)
                horizontalLineToRelative(-4f)
                verticalLineTo(36f)
                horizontalLineToRelative(4f)
                arcToRelative(60f, 60f, 0f, false, true, 0f, 120f)
                close()
            }
        }.build()
        return _PhosphorLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PhosphorLogo: ImageVector? = null
