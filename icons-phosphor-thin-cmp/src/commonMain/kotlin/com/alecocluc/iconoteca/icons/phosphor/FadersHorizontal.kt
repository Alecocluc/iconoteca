package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FadersHorizontal: ImageVector
    get() {
        if (_FadersHorizontal != null) {
            return _FadersHorizontal!!
        }
        _FadersHorizontal = ImageVector.Builder(
            name = "FadersHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(36f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 80f)
                close()
                moveToRelative(180f, 92f)
                horizontalLineTo(172f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-80f, 0f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-32f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(84f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(108f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, false, 104f, 108f)
                close()
            }
        }.build()
        return _FadersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _FadersHorizontal: ImageVector? = null
