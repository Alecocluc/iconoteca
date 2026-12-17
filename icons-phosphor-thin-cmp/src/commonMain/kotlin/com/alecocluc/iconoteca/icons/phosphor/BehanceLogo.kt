package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BehanceLogo: ImageVector
    get() {
        if (_BehanceLogo != null) {
            return _BehanceLogo!!
        }
        _BehanceLogo = ImageVector.Builder(
            name = "BehanceLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108.16f, 122.74f)
                arcTo(34f, 34f, 0f, false, false, 90f, 60f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(94f)
                arcToRelative(38f, 38f, 0f, false, false, 14.16f, -73.26f)
                close()
                moveTo(36f, 68f)
                horizontalLineTo(90f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 52f)
                horizontalLineTo(36f)
                close()
                moveTo(94f, 188f)
                horizontalLineTo(36f)
                verticalLineTo(128f)
                horizontalLineTo(94f)
                arcToRelative(30f, 30f, 0f, false, true, 0f, 60f)
                close()
                moveTo(164f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(168f)
                arcTo(4f, 4f, 0f, false, true, 164f, 80f)
                close()
                moveToRelative(36f, 28f)
                arcToRelative(44f, 44f, 0f, true, false, 35.2f, 70.41f)
                arcToRelative(4f, 4f, 0f, false, false, -6.4f, -4.81f)
                arcTo(36f, 36f, 0f, false, true, 164.22f, 156f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcTo(44.05f, 44.05f, 0f, false, false, 200f, 108f)
                close()
                moveToRelative(-35.78f, 40f)
                arcToRelative(36f, 36f, 0f, false, true, 71.56f, 0f)
                close()
            }
        }.build()
        return _BehanceLogo!!
    }

@Suppress("ObjectPropertyName")
private var _BehanceLogo: ImageVector? = null
