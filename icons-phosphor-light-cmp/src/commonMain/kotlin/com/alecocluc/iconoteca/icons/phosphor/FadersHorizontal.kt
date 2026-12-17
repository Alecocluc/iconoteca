package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FadersHorizontal: ImageVector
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
                moveTo(34f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcTo(6f, 6f, 0f, false, true, 34f, 80f)
                close()
                moveToRelative(182f, 90f)
                horizontalLineTo(174f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(182f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-80f, 0f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-32f, -60f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(86f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(110f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, false, 104f, 110f)
                close()
            }
        }.build()
        return _FadersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _FadersHorizontal: ImageVector? = null
